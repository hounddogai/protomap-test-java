package com.acme.finance.taxops.nexus.nexusdigest;

/** Where a weighted nexus digest is in its life cycle. */
public enum WeightedNexusDigestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedNexusDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
