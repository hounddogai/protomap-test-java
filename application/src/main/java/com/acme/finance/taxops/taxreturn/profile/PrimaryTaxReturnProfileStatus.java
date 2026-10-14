package com.acme.finance.taxops.taxreturn.profile;

/** Where a primary tax return profile is in its life cycle. */
public enum PrimaryTaxReturnProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryTaxReturnProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
