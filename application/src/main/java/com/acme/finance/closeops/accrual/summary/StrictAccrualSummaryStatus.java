package com.acme.finance.closeops.accrual.summary;

/** Where a strict accrual summary is in its life cycle. */
public enum StrictAccrualSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictAccrualSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
