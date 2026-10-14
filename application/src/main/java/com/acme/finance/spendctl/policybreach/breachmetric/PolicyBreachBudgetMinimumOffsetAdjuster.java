package com.acme.finance.spendctl.policybreach.breachmetric;

public record PolicyBreachBudgetMinimumOffsetAdjuster(double weight) implements PolicyBreachBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachBudget item, double value) {
        return value + item.getMinimum() * weight;
    }
}
