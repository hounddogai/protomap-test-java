package com.acme.finance.taxops.nexus.recorditem;

/** Where a adaptive nexus summary is in its life cycle. */
public enum AdaptiveNexusSummaryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveNexusSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
