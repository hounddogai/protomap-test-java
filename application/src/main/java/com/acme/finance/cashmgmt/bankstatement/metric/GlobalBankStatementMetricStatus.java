package com.acme.finance.cashmgmt.bankstatement.metric;

/** Where a global bank statement metric is in its life cycle. */
public enum GlobalBankStatementMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalBankStatementMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
