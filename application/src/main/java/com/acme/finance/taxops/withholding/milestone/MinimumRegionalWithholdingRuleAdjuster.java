package com.acme.finance.taxops.withholding.milestone;

public record MinimumRegionalWithholdingRuleAdjuster(double minimum) implements RegionalWithholdingRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalWithholdingRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
