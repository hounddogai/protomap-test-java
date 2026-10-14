package com.acme.finance.cashmgmt.bankstatement.audit;

/** Where a manual bank statement group is in its life cycle. */
public enum ManualBankStatementGroupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualBankStatementGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
