package com.acme.finance.cashmgmt.bankstatement.digest;

/** Where a pending bank statement estimate is in its life cycle. */
public enum PendingBankStatementEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingBankStatementEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
