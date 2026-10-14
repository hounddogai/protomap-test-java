package com.acme.finance.leasing.amortization.amortizationcycle;

/** Where a default amortization cycle is in its life cycle. */
public enum DefaultAmortizationCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultAmortizationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
