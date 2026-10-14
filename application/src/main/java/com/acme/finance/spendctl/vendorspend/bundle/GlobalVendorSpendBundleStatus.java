package com.acme.finance.spendctl.vendorspend.bundle;

/** Where a global vendor spend bundle is in its life cycle. */
public enum GlobalVendorSpendBundleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalVendorSpendBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
