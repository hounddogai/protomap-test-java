package com.acme.finance.leasing.rightofuse.rollup;

/** Where a right of use rollup is in its life cycle. */
public enum RightOfUseRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RightOfUseRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
