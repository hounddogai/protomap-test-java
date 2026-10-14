package com.acme.finance.leasing.lease.agreement;

public record GlobalLeaseBudgetBudgetOffsetAdjuster(double weight) implements GlobalLeaseBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(GlobalLeaseBudget item, double value) {
        return value + item.getBudget() * weight;
    }
}
