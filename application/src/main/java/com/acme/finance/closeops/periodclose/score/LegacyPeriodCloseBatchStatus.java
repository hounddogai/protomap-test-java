package com.acme.finance.closeops.periodclose.score;

/** Where a legacy period close batch is in its life cycle. */
public enum LegacyPeriodCloseBatchStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyPeriodCloseBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
