package com.acme.finance.taxops.provision.preference;

/** Where a rolling provision summary is in its life cycle. */
public enum RollingProvisionSummaryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingProvisionSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
