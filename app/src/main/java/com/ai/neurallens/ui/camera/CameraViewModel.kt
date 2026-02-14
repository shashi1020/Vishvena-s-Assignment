package com.ai.neurallens.ui.camera

import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.ai.neurallens.domain.FaceDetectionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CameraViewModel @Inject constructor(
    private val faceDetectionManager: FaceDetectionManager
) : ViewModel() {

    var isFaceDetected = mutableStateOf(false)
        private set
    var lensFacing = mutableStateOf(CameraSelector.LENS_FACING_FRONT)
        private set
    fun onFaceDetectionResult(detected: Boolean) {
        isFaceDetected.value = detected
    }
    fun toggleCamera() {
        if (lensFacing.value == CameraSelector.LENS_FACING_FRONT) {
            lensFacing.value = CameraSelector.LENS_FACING_BACK
        } else {
            lensFacing.value = CameraSelector.LENS_FACING_FRONT
        }
    }
    fun getFaceAnalyzer(): ImageAnalysis.Analyzer {
        return ImageAnalysis.Analyzer { imageProxy ->
            faceDetectionManager.processImage(imageProxy) { detected ->
                onFaceDetectionResult(detected)
            }
        }
    }
}