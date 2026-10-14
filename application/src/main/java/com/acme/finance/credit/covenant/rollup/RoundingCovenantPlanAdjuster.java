package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantPlanAdjuster(double step) implements CovenantPlanAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
