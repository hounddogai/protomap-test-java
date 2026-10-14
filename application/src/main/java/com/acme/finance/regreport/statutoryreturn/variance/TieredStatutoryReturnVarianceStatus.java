package com.acme.finance.regreport.statutoryreturn.variance;

/** Where a tiered statutory return variance is in its life cycle. */
public enum TieredStatutoryReturnVarianceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TieredStatutoryReturnVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
