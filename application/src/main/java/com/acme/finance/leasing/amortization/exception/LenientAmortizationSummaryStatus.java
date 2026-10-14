package com.acme.finance.leasing.amortization.exception;

/** Where a lenient amortization summary is in its life cycle. */
public enum LenientAmortizationSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientAmortizationSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
