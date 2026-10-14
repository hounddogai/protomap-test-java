package com.acme.finance.investor.allocation.rule;

public record MinimumRegionalAllocationRuleAdjuster(double minimum) implements RegionalAllocationRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalAllocationRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
