package com.acme.finance.revrec.performanceobligation.segment;

/** Where a performance obligation bundle is in its life cycle. */
public enum PerformanceObligationBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PerformanceObligationBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
