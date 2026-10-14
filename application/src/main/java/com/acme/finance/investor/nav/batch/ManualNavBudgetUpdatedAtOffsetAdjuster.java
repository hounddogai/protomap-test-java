package com.acme.finance.investor.nav.batch;

public record ManualNavBudgetUpdatedAtOffsetAdjuster(double weight) implements ManualNavBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ManualNavBudget item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
