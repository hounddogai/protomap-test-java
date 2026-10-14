package com.acme.finance.leasing.rightofuse.exception;

/** Where a scheduled right of use request is in its life cycle. */
public enum ScheduledRightOfUseRequestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledRightOfUseRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
