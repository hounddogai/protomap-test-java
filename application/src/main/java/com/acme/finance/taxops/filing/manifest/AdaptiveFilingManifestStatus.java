package com.acme.finance.taxops.filing.manifest;

/** Where a adaptive filing manifest is in its life cycle. */
public enum AdaptiveFilingManifestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveFilingManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
