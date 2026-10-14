package com.acme.finance.fpna.planversion.profile;

public record PendingPlanVersionBudgetWindowDaysOffsetAdjuster(
        double weight) implements PendingPlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(PendingPlanVersionBudget item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
