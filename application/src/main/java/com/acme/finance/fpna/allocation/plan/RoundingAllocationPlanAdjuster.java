package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationPlanAdjuster(double step) implements AllocationPlanModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
