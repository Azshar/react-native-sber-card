package com.sbercard

import com.facebook.react.bridge.ReactApplicationContext

class SberCardModule(reactContext: ReactApplicationContext) :
  NativeSberCardSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = NativeSberCardSpec.NAME
  }
}
