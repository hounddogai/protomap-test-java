package com.acme.finance.investor.allocation.item;

public record PercentAllocationRuleAdjuster(double percent) implements AllocationRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
