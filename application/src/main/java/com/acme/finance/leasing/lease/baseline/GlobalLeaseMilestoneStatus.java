package com.acme.finance.leasing.lease.baseline;

/** Where a global lease milestone is in its life cycle. */
public enum GlobalLeaseMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalLeaseMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
