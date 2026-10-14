package com.acme.finance.leasing.amortization.amortizationrule;

/** Where a regional amortization rule is in its life cycle. */
public enum RegionalAmortizationRuleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalAmortizationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
