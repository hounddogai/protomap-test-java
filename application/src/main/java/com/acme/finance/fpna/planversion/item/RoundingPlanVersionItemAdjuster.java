package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionItemAdjuster(double step) implements PlanVersionItemStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
