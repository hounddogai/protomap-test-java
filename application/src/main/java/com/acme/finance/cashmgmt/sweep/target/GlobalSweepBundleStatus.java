package com.acme.finance.cashmgmt.sweep.target;

/** Where a global sweep bundle is in its life cycle. */
public enum GlobalSweepBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalSweepBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
