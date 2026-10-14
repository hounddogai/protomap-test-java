package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveHeadcountPlanCheckpointAdjuster(
        double step) implements AdaptiveHeadcountPlanCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveHeadcountPlanCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
