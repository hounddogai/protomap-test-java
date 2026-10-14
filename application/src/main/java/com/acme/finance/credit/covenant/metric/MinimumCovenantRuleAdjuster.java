package com.acme.finance.credit.covenant.metric;

public record MinimumCovenantRuleAdjuster(double minimum) implements CovenantRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
