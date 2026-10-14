package com.acme.finance.investor.distribution.target;

/** Where a fallback distribution variance is in its life cycle. */
public enum FallbackDistributionVarianceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackDistributionVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
