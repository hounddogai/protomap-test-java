package com.acme.finance.credit.limitbreach.digest;

/** Where a legacy limit breach slot is in its life cycle. */
public enum LegacyLimitBreachSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyLimitBreachSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
