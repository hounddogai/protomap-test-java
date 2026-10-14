package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** Where a strict bank statement draft is in its life cycle. */
public enum StrictBankStatementDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictBankStatementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
