package com.sbercard

import com.facebook.react.bridge.ReactApplicationContext

class SberCardModule(reactContext: ReactApplicationContext) :
  NativeSberCardSpec(reactContext) {

  companion object {
    const val NAME = NativeSberCardSpec.NAME
  }

  override fun getName(): String = NAME

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  override fun initialize() {
    super.initialize()
  }

  override fun invalidate() {
    super.invalidate()
  }
}
