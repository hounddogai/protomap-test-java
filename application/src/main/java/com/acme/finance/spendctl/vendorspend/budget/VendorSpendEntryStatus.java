package com.acme.finance.spendctl.vendorspend.budget;

/** Where a vendor spend entry is in its life cycle. */
public enum VendorSpendEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    VendorSpendEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
