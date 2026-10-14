package com.acme.finance.leasing.rightofuse.exception;

/** Where a right of use group is in its life cycle. */
public enum RightOfUseGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RightOfUseGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
