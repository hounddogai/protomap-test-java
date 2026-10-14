package com.acme.finance.spendctl.policybreach.audit;

public record CapPolicyBreachRuleAdjuster(double cap) implements PolicyBreachRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachRule item, double value) {
        return Math.min(value, cap);
    }
}
