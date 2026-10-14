package com.acme.finance.credit.exposure.manifest;

public final class ManualExposureThresholds {
    private ManualExposureThresholds() {}

    /** Starts a manual exposure threshold in status idle. */
    public static ManualExposureThreshold newManualExposureThreshold(String code, String name) {
        return new ManualExposureThreshold(code, name, false, 0.0, "", ManualExposureThresholdStatus.IDLE);
    }
}
