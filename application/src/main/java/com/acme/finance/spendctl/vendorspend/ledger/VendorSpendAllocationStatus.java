package com.acme.finance.spendctl.vendorspend.ledger;

/** Where a vendor spend allocation is in its life cycle. */
public enum VendorSpendAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VendorSpendAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
