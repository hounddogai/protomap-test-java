package com.acme.finance.cashmgmt.bankstatement.claim;

/** Where a fallback bank statement record is in its life cycle. */
public enum FallbackBankStatementRecordStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackBankStatementRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
