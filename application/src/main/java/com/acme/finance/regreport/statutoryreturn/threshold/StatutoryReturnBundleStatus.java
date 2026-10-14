package com.acme.finance.regreport.statutoryreturn.threshold;

/** Where a statutory return bundle is in its life cycle. */
public enum StatutoryReturnBundleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StatutoryReturnBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
