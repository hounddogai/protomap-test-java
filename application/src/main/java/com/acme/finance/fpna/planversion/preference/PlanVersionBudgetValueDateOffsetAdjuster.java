package com.acme.finance.fpna.planversion.preference;

public record PlanVersionBudgetValueDateOffsetAdjuster(double weight) implements PlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(PlanVersionBudget item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
