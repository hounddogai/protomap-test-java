package com.acme.finance.credit.collateral.digest;

/** Where a collateral entry is in its life cycle. */
public enum CollateralEntryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CollateralEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
