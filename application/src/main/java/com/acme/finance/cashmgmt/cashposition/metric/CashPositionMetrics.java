package com.acme.finance.cashmgmt.cashposition.metric;

public final class CashPositionMetrics {
    private CashPositionMetrics() {}

    /** Starts a cash position metric in status idle. */
    public static CashPositionMetric newCashPositionMetric(String code, String name) {
        return new CashPositionMetric(code, name, "", "", 0.0, 0, CashPositionMetricStatus.IDLE);
    }
}
