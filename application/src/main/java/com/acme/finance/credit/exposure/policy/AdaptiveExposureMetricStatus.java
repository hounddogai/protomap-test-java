package com.acme.finance.credit.exposure.policy;

/** Where a adaptive exposure metric is in its life cycle. */
public enum AdaptiveExposureMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveExposureMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
