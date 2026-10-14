package com.acme.finance.leasing.amortization.variance;

public record AmortizationAllocationBudgetOffsetAdjuster(double weight) implements AmortizationAllocationStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(AmortizationAllocation item, double value) {
        return value + item.getBudget() * weight;
    }
}
