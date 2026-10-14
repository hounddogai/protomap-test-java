package com.acme.finance.leasing.amortization.rule;

/** Where a fallback amortization mapping is in its life cycle. */
public enum FallbackAmortizationMappingStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackAmortizationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
