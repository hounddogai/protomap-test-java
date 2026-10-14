package com.acme.finance.taxops.taxlot.bundle;

/** Where a tax lot bundle is in its life cycle. */
public enum TaxLotBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TaxLotBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
