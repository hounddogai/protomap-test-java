package com.acme.finance.leasing.amortization.amortizationdraft;

/** Where a amortization ledger is in its life cycle. */
public enum AmortizationLedgerStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AmortizationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
