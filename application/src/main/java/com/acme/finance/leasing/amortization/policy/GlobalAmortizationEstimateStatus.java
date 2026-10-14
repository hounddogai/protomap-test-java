package com.acme.finance.leasing.amortization.policy;

/** Where a global amortization estimate is in its life cycle. */
public enum GlobalAmortizationEstimateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalAmortizationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
