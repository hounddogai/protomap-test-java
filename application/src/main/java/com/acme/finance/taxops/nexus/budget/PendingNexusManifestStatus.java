package com.acme.finance.taxops.nexus.budget;

/** Where a pending nexus manifest is in its life cycle. */
public enum PendingNexusManifestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PendingNexusManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
