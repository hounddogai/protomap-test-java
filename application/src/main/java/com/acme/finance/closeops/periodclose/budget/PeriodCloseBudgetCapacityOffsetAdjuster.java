package com.acme.finance.closeops.periodclose.budget;

public record PeriodCloseBudgetCapacityOffsetAdjuster(double weight) implements PeriodCloseBudgetModifier {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseBudget item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
