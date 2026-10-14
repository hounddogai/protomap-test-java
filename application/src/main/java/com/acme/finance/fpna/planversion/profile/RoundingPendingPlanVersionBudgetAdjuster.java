package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingPlanVersionBudgetAdjuster(double step) implements PendingPlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingPlanVersionBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
