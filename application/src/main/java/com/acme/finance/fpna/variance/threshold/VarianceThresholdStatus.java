package com.acme.finance.fpna.variance.threshold;

/** Where a variance threshold is in its life cycle. */
public enum VarianceThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    VarianceThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
