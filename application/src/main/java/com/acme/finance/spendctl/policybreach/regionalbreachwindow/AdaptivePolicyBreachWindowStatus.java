package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

/** Where a adaptive policy breach window is in its life cycle. */
public enum AdaptivePolicyBreachWindowStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptivePolicyBreachWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
