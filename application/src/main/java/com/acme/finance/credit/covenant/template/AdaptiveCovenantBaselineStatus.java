package com.acme.finance.credit.covenant.template;

/** Where a adaptive covenant baseline is in its life cycle. */
public enum AdaptiveCovenantBaselineStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveCovenantBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
