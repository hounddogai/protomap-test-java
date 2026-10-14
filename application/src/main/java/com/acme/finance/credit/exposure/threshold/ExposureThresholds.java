package com.acme.finance.credit.exposure.threshold;

public final class ExposureThresholds {
    private ExposureThresholds() {}

    /** Starts a exposure threshold in status planned. */
    public static ExposureThreshold newExposureThreshold(String code, String label) {
        return new ExposureThreshold(code, label, "", "", "", 0.0, "", 0, 0, 0.0, 0.0, ExposureThresholdStatus.PLANNED);
    }
}
