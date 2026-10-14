package com.acme.finance.taxops.taxreturn.returngroup;

/** Where a capped tax return slot is in its life cycle. */
public enum CappedTaxReturnSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CappedTaxReturnSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
