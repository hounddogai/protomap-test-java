package com.acme.finance.spendctl.policybreach.breachwindow;

/** Where a manual policy breach rule is in its life cycle. */
public enum ManualPolicyBreachRuleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualPolicyBreachRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
