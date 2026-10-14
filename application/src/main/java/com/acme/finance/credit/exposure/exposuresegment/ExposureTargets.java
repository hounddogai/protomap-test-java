package com.acme.finance.credit.exposure.exposuresegment;

public final class ExposureTargets {
    private ExposureTargets() {}

    /** Starts a exposure target in status proposed. */
    public static ExposureTarget newExposureTarget(String code, String label) {
        return new ExposureTarget(code, label, 0.0, 0.0, "", "", "", "", 0.0, 0, "", ExposureTargetStatus.PROPOSED);
    }
}
