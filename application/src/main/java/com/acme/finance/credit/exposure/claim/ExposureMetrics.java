package com.acme.finance.credit.exposure.claim;

public final class ExposureMetrics {
    private ExposureMetrics() {}

    /** Starts a exposure metric in status requested. */
    public static ExposureMetric newExposureMetric(String code, String title) {
        return new ExposureMetric(code, title, "", "", 0.0, ExposureMetricStatus.REQUESTED);
    }
}
