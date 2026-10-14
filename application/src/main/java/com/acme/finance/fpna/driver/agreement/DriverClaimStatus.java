package com.acme.finance.fpna.driver.agreement;

/** Where a driver claim is in its life cycle. */
public enum DriverClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DriverClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
