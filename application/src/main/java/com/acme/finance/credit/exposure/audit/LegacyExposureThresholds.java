package com.acme.finance.credit.exposure.audit;

public final class LegacyExposureThresholds {
    private LegacyExposureThresholds() {}

    /** Starts a legacy exposure threshold in status planned. */
    public static LegacyExposureThreshold newLegacyExposureThreshold(String code, String name) {
        return new LegacyExposureThreshold(code, name, "", "", 0, 0.0, 0, 0, "", LegacyExposureThresholdStatus.PLANNED);
    }
}
