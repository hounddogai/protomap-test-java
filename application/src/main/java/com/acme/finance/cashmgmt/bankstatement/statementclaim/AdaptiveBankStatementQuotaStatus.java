package com.acme.finance.cashmgmt.bankstatement.statementclaim;

/** Where a adaptive bank statement quota is in its life cycle. */
public enum AdaptiveBankStatementQuotaStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveBankStatementQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
