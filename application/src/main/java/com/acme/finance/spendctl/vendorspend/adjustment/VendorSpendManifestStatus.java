package com.acme.finance.spendctl.vendorspend.adjustment;

/** Where a vendor spend manifest is in its life cycle. */
public enum VendorSpendManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VendorSpendManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
