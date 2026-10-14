package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackHeadcountPlanBudgetAdjuster(double step) implements FallbackHeadcountPlanBudgetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackHeadcountPlanBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
