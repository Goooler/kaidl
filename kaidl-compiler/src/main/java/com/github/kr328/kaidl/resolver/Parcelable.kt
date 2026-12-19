package com.github.kr328.kaidl.resolver

import com.google.devtools.ksp.getClassDeclarationByName
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.symbol.ClassKind
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.squareup.kotlinpoet.TypeName

private val parcelableTypeCache: MutableMap<String, ParcelableType> = mutableMapOf()

val TypeName.parcelableType: ParcelableType
  get() {
    return parcelableTypeCache.getOrPut(this.canonicalName) {
      loadResolver().run {
        val clazz =
          getClassDeclarationByName(canonicalName)
            ?: throw ClassNotFoundException("$canonicalName not found")

        when {
          clazz.getAnnotationByName(INTERFACE) != null -> ParcelableType.BinderInterface
          clazz.getSuperByName(IINTERFACE) != null -> ParcelableType.AidlInterface
          isParcelable(clazz) -> ParcelableType.Parcelable
          clazz.getSuperByName(SERIALIZABLE) != null -> ParcelableType.Serializable
          clazz.classKind == ClassKind.ENUM_CLASS -> ParcelableType.Enum
          else -> throw IllegalArgumentException("unsupported type $canonicalName")
        }
      }
    }
  }

private fun Resolver.isParcelable(clazz: KSClassDeclaration): Boolean {
  // A compiled KMP model can implement Parcelable through an actual typealias.
  val parcelable = getClassDeclarationByName(PARCELABLE.canonicalName) ?: return false
  return clazz != parcelable &&
    parcelable.asStarProjectedType().isAssignableFrom(clazz.asStarProjectedType())
}
