package com.acme.finance.credit.covenant.preference;

/** Where a manual covenant tier is in its life cycle. */
public enum ManualCovenantTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualCovenantTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
