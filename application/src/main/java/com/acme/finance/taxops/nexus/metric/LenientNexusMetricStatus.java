package com.acme.finance.taxops.nexus.metric;

/** Where a lenient nexus metric is in its life cycle. */
public enum LenientNexusMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientNexusMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
