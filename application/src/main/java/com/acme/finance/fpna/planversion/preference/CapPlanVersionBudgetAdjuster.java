package com.acme.finance.fpna.planversion.preference;

public record CapPlanVersionBudgetAdjuster(double cap) implements PlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionBudget item, double value) {
        return Math.min(value, cap);
    }
}
