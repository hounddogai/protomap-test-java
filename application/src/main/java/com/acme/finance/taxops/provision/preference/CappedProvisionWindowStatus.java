package com.acme.finance.taxops.provision.preference;

/** Where a capped provision window is in its life cycle. */
public enum CappedProvisionWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedProvisionWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
