package com.acme.finance.credit.limitbreach.estimate;

/** Where a default limit breach quota is in its life cycle. */
public enum DefaultLimitBreachQuotaStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultLimitBreachQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
