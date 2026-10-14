package com.acme.finance.spendctl.policybreach.breachwindow;

public record CapManualPolicyBreachRuleAdjuster(double cap) implements ManualPolicyBreachRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPolicyBreachRule item, double value) {
        return Math.min(value, cap);
    }
}
