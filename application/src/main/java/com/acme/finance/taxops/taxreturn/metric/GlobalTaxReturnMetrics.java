package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;

public final class GlobalTaxReturnMetrics {
    private GlobalTaxReturnMetrics() {}

    /** Starts a global tax return metric in status created. */
    public static GlobalTaxReturnMetric newGlobalTaxReturnMetric(String code, String label) {
        return new GlobalTaxReturnMetric(
                code,
                label,
                0.0,
                0,
                new ArrayList<>(),
                0.0,
                "",
                0,
                0,
                GlobalTaxReturnMetricStatus.CREATED);
    }
}
