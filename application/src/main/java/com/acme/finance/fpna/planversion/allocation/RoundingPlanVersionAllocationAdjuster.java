package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionAllocationAdjuster(double step) implements PlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
