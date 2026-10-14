package com.acme.finance.investor.capitalcall.metric;

/** Where a adaptive capital call metric is in its life cycle. */
public enum AdaptiveCapitalCallMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveCapitalCallMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
