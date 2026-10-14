package com.acme.finance.leasing.amortization.amortizationsummary;

/** Where a weighted amortization override is in its life cycle. */
public enum WeightedAmortizationOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedAmortizationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
