package com.acme.finance.cashmgmt.bankstatement.audit;

/** Where a bank statement audit is in its life cycle. */
public enum BankStatementAuditStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BankStatementAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
