package com.acme.finance.taxops.provision.agreement;

/** Where a pending provision checkpoint is in its life cycle. */
public enum PendingProvisionCheckpointStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingProvisionCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
