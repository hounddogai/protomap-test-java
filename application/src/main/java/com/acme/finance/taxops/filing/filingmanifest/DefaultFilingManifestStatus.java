package com.acme.finance.taxops.filing.filingmanifest;

/** Where a default filing manifest is in its life cycle. */
public enum DefaultFilingManifestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultFilingManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
