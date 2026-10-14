package com.acme.finance.leasing.rightofuse.rollup;

/** Where a lenient right of use tier is in its life cycle. */
public enum LenientRightOfUseTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientRightOfUseTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
