package com.acme.finance.revrec.deferral.rollup;

public final class DeferralMetrics {
    private DeferralMetrics() {}

    /** Starts a deferral metric in status planned. */
    public static DeferralMetric newDeferralMetric(String code, String title) {
        return new DeferralMetric(code, title, 0.0, 0.0, "", 0, 0, 0, 0, 0.0, DeferralMetricStatus.PLANNED);
    }
}
