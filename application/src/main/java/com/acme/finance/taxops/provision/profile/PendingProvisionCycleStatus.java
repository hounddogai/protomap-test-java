package com.acme.finance.taxops.provision.profile;

/** Where a pending provision cycle is in its life cycle. */
public enum PendingProvisionCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingProvisionCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
