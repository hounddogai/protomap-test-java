package com.acme.finance.taxops.taxreturn.profile;

public record TaxReturnBudgetWeightOffsetAdjuster(double weight) implements TaxReturnBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(TaxReturnBudget item, double value) {
        return value + item.getWeight() * weight;
    }
}
