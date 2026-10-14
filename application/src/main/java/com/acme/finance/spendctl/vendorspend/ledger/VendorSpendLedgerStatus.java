package com.acme.finance.spendctl.vendorspend.ledger;

/** Where a vendor spend ledger is in its life cycle. */
public enum VendorSpendLedgerStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    VendorSpendLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
