package com.acme.finance.revrec.performanceobligation.obligationentry;

/** Where a performance obligation review is in its life cycle. */
public enum PerformanceObligationReviewStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PerformanceObligationReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
