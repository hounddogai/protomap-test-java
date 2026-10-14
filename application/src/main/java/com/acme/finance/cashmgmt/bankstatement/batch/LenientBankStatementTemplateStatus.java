package com.acme.finance.cashmgmt.bankstatement.batch;

/** Where a lenient bank statement template is in its life cycle. */
public enum LenientBankStatementTemplateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LenientBankStatementTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
