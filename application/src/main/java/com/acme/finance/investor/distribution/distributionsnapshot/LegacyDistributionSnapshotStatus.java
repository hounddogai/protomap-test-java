package com.acme.finance.investor.distribution.distributionsnapshot;

/** Where a legacy distribution snapshot is in its life cycle. */
public enum LegacyDistributionSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyDistributionSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
