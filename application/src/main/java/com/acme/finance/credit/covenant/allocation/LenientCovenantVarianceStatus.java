package com.acme.finance.credit.covenant.allocation;

/** Where a lenient covenant variance is in its life cycle. */
public enum LenientCovenantVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientCovenantVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
