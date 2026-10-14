package com.acme.finance.spendctl.vendorspend.exception;

/** Where a vendor spend policy is in its life cycle. */
public enum VendorSpendPolicyStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    VendorSpendPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
