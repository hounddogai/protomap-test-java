package com.acme.finance.investor.distribution.profile;

/** Where a adaptive distribution checkpoint is in its life cycle. */
public enum AdaptiveDistributionCheckpointStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveDistributionCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
