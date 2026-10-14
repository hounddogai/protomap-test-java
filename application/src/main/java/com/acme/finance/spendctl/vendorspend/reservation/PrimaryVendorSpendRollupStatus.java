package com.acme.finance.spendctl.vendorspend.reservation;

/** Where a primary vendor spend rollup is in its life cycle. */
public enum PrimaryVendorSpendRollupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryVendorSpendRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
