package com.acme.finance.taxops.filing.allocation;

/** Where a filing notice is in its life cycle. */
public enum FilingNoticeStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FilingNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
