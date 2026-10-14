package com.acme.finance.taxops.nexus.checkpoint;

/** Where a nexus variance is in its life cycle. */
public enum NexusVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    NexusVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
