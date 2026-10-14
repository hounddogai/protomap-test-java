package com.acme.finance.taxops.withholding.milestone;

/** Where a weighted withholding agreement is in its life cycle. */
public enum WeightedWithholdingAgreementStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedWithholdingAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
