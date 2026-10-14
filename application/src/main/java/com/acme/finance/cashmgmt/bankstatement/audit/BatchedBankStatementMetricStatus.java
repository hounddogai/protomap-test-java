package com.acme.finance.cashmgmt.bankstatement.audit;

/** Where a batched bank statement metric is in its life cycle. */
public enum BatchedBankStatementMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedBankStatementMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
