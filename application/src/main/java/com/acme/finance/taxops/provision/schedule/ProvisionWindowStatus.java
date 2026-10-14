package com.acme.finance.taxops.provision.schedule;

/** Where a provision window is in its life cycle. */
public enum ProvisionWindowStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ProvisionWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
