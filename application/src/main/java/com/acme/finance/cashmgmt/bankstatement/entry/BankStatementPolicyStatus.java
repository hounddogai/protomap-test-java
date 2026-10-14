package com.acme.finance.cashmgmt.bankstatement.entry;

/** Where a bank statement policy is in its life cycle. */
public enum BankStatementPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BankStatementPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
