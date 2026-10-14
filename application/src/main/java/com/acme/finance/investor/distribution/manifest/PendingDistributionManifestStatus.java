package com.acme.finance.investor.distribution.manifest;

/** Where a pending distribution manifest is in its life cycle. */
public enum PendingDistributionManifestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingDistributionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
