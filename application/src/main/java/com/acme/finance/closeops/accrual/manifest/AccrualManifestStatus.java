package com.acme.finance.closeops.accrual.manifest;

/** Where a accrual manifest is in its life cycle. */
public enum AccrualManifestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AccrualManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
