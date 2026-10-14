package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledPlanVersionRequestAdjuster(double step) implements ScheduledPlanVersionRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledPlanVersionRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
