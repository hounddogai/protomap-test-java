package com.acme.finance.regreport.filing.rule;

public record MinimumFilingRuleAdjuster(double minimum) implements FilingRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
