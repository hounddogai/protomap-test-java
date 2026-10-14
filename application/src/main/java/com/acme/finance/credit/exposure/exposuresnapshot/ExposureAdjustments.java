package com.acme.finance.credit.exposure.exposuresnapshot;

public final class ExposureAdjustments {
    private ExposureAdjustments() {}

    /** Starts a exposure adjustment in status open. */
    public static ExposureAdjustment newExposureAdjustment(String code, String title) {
        return new ExposureAdjustment(code, title, "", false, 0.0, "", 0.0, ExposureAdjustmentStatus.OPEN);
    }
}
