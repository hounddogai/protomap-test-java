package com.acme.finance.leasing.rightofuse.exception;

/** Where a lenient right of use slot is in its life cycle. */
public enum LenientRightOfUseSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientRightOfUseSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
