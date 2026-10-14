package com.acme.finance.cashmgmt.bankstatement.entry;

/** Where a bank statement template is in its life cycle. */
public enum BankStatementTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BankStatementTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
