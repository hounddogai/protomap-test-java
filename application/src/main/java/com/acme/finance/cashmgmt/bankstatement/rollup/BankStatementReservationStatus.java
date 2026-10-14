package com.acme.finance.cashmgmt.bankstatement.rollup;

/** Where a bank statement reservation is in its life cycle. */
public enum BankStatementReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BankStatementReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
