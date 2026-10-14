package com.acme.finance.leasing.amortization.amortizationrule;

/** Where a legacy amortization budget is in its life cycle. */
public enum LegacyAmortizationBudgetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyAmortizationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
