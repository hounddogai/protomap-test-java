package com.acme.finance.leasing.amortization.amortizationrule;

public record MinimumRegionalAmortizationRuleAdjuster(double minimum) implements RegionalAmortizationRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalAmortizationRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
