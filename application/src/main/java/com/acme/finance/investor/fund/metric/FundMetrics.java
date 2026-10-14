package com.acme.finance.investor.fund.metric;

import java.util.HashMap;

public final class FundMetrics {
    private FundMetrics() {}

    /** Starts a fund metric in status planned. */
    public static FundMetric newFundMetric(String code, String name) {
        return new FundMetric(code, name, 0, false, 0, "", false, 0.0, 0, 0, new HashMap<>(), FundMetricStatus.PLANNED);
    }
}
