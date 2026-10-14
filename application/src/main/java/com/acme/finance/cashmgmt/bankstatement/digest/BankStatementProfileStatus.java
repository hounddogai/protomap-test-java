package com.acme.finance.cashmgmt.bankstatement.digest;

/** Where a bank statement profile is in its life cycle. */
public enum BankStatementProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BankStatementProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
