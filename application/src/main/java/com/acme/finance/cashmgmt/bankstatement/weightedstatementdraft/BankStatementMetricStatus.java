package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** Where a bank statement metric is in its life cycle. */
public enum BankStatementMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BankStatementMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
