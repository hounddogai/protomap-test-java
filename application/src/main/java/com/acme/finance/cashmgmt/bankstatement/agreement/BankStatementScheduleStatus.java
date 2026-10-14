package com.acme.finance.cashmgmt.bankstatement.agreement;

/** Where a bank statement schedule is in its life cycle. */
public enum BankStatementScheduleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BankStatementScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
