package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryHeadcountPlanCheckpointAdjuster(
        double step) implements PrimaryHeadcountPlanCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
