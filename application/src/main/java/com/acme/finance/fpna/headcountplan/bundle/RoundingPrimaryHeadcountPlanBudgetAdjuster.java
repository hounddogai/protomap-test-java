package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryHeadcountPlanBudgetAdjuster(double step) implements PrimaryHeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
