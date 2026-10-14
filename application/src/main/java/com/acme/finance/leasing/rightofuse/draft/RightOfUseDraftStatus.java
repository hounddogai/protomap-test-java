package com.acme.finance.leasing.rightofuse.draft;

/** Where a right of use draft is in its life cycle. */
public enum RightOfUseDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RightOfUseDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
