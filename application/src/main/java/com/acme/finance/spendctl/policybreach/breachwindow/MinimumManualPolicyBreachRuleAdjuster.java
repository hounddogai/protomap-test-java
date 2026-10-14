package com.acme.finance.spendctl.policybreach.breachwindow;

public record MinimumManualPolicyBreachRuleAdjuster(double minimum) implements ManualPolicyBreachRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPolicyBreachRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
