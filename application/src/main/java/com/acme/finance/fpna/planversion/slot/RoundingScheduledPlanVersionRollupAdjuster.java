package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledPlanVersionRollupAdjuster(double step) implements ScheduledPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledPlanVersionRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
