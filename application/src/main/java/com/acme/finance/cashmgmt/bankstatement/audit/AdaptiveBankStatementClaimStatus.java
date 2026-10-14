package com.acme.finance.cashmgmt.bankstatement.audit;

/** Where a adaptive bank statement claim is in its life cycle. */
public enum AdaptiveBankStatementClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveBankStatementClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
