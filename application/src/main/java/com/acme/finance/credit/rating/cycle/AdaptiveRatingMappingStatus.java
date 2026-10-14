package com.acme.finance.credit.rating.cycle;

/** Where a adaptive rating mapping is in its life cycle. */
public enum AdaptiveRatingMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveRatingMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
