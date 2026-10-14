package com.acme.finance.leasing.rightofuse.metric;

/** Where a right of use bundle is in its life cycle. */
public enum RightOfUseBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RightOfUseBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
