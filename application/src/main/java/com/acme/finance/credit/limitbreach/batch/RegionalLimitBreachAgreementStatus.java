package com.acme.finance.credit.limitbreach.batch;

/** Where a regional limit breach agreement is in its life cycle. */
public enum RegionalLimitBreachAgreementStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalLimitBreachAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
