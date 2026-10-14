package com.acme.finance.taxops.provision.provisionthreshold;

/** Where a strict provision threshold is in its life cycle. */
public enum StrictProvisionThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictProvisionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
