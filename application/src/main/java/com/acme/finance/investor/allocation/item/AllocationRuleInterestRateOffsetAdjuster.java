package com.acme.finance.investor.allocation.item;

public record AllocationRuleInterestRateOffsetAdjuster(double weight) implements AllocationRuleStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(AllocationRule item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
