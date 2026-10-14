package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** Where a bank statement proposal is in its life cycle. */
public enum BankStatementProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BankStatementProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
