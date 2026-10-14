package com.acme.finance.credit.exposure.variance;

public final class ExposureVariances {
    private ExposureVariances() {}

    /** Starts a exposure variance in status proposed. */
    public static ExposureVariance newExposureVariance(String code, String label) {
        return new ExposureVariance(code, label, "", 0.0, "", 0, "", 0, ExposureVarianceStatus.PROPOSED);
    }
}
