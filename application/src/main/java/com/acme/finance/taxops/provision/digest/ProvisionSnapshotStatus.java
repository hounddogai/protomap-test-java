package com.acme.finance.taxops.provision.digest;

/** Where a provision snapshot is in its life cycle. */
public enum ProvisionSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ProvisionSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
