package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictCovenantPlanAdjuster(double step) implements StrictCovenantPlanModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictCovenantPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
