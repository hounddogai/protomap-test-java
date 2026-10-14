package com.acme.finance.regreport.statutoryreturn.cycle;

/** Where a weighted statutory return cycle is in its life cycle. */
public enum WeightedStatutoryReturnCycleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedStatutoryReturnCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
