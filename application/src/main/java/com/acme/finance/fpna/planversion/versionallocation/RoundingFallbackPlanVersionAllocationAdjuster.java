package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPlanVersionAllocationAdjuster(
        double step) implements FallbackPlanVersionAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPlanVersionAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
