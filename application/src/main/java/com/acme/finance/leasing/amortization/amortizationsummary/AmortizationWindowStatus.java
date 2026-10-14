package com.acme.finance.leasing.amortization.amortizationsummary;

/** Where a amortization window is in its life cycle. */
public enum AmortizationWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AmortizationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
