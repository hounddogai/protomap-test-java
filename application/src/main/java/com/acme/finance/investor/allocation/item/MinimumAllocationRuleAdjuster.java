package com.acme.finance.investor.allocation.item;

public record MinimumAllocationRuleAdjuster(double minimum) implements AllocationRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
