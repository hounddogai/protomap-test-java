package com.acme.finance.fpna.planversion.allocation;

public record ManualPlanVersionBudgetCreatedAtOffsetAdjuster(double weight) implements ManualPlanVersionBudgetStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(ManualPlanVersionBudget item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
