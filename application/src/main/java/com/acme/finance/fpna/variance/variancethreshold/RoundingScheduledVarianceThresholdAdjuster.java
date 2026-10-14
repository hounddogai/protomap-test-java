package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledVarianceThresholdAdjuster(double step) implements ScheduledVarianceThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledVarianceThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
