package com.acme.finance.credit.creditline.lineassignment;

/** Where a adaptive credit line mapping is in its life cycle. */
public enum AdaptiveCreditLineMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveCreditLineMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
