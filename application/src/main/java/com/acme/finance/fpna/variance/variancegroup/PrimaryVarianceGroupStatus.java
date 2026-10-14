package com.acme.finance.fpna.variance.variancegroup;

/** Where a primary variance group is in its life cycle. */
public enum PrimaryVarianceGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryVarianceGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
