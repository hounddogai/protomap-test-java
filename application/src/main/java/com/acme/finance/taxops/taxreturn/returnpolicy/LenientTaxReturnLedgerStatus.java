package com.acme.finance.taxops.taxreturn.returnpolicy;

/** Where a lenient tax return ledger is in its life cycle. */
public enum LenientTaxReturnLedgerStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientTaxReturnLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
