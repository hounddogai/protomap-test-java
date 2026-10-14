package com.acme.finance.investor.distribution.batch;

/** Where a regional distribution manifest is in its life cycle. */
public enum RegionalDistributionManifestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalDistributionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
