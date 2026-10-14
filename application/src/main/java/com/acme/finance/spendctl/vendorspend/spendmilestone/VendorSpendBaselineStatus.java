package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** Where a vendor spend baseline is in its life cycle. */
public enum VendorSpendBaselineStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    VendorSpendBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
