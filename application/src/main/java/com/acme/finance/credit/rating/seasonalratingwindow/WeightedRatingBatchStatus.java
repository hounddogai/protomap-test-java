package com.acme.finance.credit.rating.seasonalratingwindow;

/** Where a weighted rating batch is in its life cycle. */
public enum WeightedRatingBatchStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedRatingBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
