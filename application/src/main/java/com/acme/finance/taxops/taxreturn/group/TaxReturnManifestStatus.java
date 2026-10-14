package com.acme.finance.taxops.taxreturn.group;

/** Where a tax return manifest is in its life cycle. */
public enum TaxReturnManifestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxReturnManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
