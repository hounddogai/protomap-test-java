package com.acme.finance.credit.collateral.recorditem;

/** Where a collateral bundle is in its life cycle. */
public enum CollateralBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CollateralBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
