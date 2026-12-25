package dev.huynh.nfc_manager_android

import android.content.pm.PackageManager
import android.nfc.NfcAdapter
import android.os.Build
import androidx.annotation.ChecksSdkIntAtLeast

/** Checks the device's NFC and HCE support. */
internal class FeatureChecker(
    private val nfcAdapter: NfcAdapter?,
    private val packageManager: PackageManager,
    private val sdkInt: Int = Build.VERSION.SDK_INT,
) {
    fun isHceSupported(): Boolean = packageManager.hasSystemFeature(PackageManager.FEATURE_NFC_HOST_CARD_EMULATION)

    fun isNfcSupported(): Boolean = nfcAdapter != null

    fun isNfcEnabled(): Boolean = nfcAdapter?.isEnabled == true

    @ChecksSdkIntAtLeast(api = Build.VERSION_CODES.Q)
    fun supportsNfcPanel(): Boolean = sdkInt >= Build.VERSION_CODES.Q
}
