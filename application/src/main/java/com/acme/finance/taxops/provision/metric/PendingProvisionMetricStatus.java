package com.acme.finance.taxops.provision.metric;

/** Where a pending provision metric is in its life cycle. */
public enum PendingProvisionMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingProvisionMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
