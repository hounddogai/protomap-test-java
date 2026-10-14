package com.acme.finance.closeops.consolidation.target;

/** Where a consolidation agreement is in its life cycle. */
public enum ConsolidationAgreementStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ConsolidationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
