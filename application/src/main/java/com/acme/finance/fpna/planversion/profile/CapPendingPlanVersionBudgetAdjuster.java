package com.acme.finance.fpna.planversion.profile;

public record CapPendingPlanVersionBudgetAdjuster(double cap) implements PendingPlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingPlanVersionBudget item, double value) {
        return Math.min(value, cap);
    }
}
