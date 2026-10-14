package com.acme.finance.investor.fund.fundmetric;

public final class LegacyFundMetrics {
    private LegacyFundMetrics() {}

    /** Starts a legacy fund metric in status draft. */
    public static LegacyFundMetric newLegacyFundMetric(String code, String title) {
        return new LegacyFundMetric(code, title, 0.0, "", 0.0, "", 0, 0, 0, false, 0.0, LegacyFundMetricStatus.DRAFT);
    }
}
