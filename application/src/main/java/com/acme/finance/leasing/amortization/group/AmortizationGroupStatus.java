package com.acme.finance.leasing.amortization.group;

/** Where a amortization group is in its life cycle. */
public enum AmortizationGroupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AmortizationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
