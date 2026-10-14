package com.acme.finance.revrec.deferral.rollup;

/** Where a primary deferral summary is in its life cycle. */
public enum PrimaryDeferralSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryDeferralSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
