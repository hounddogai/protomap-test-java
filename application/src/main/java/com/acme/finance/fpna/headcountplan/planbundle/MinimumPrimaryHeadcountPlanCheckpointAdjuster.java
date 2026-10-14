package com.acme.finance.fpna.headcountplan.planbundle;

public record MinimumPrimaryHeadcountPlanCheckpointAdjuster(
        double minimum) implements PrimaryHeadcountPlanCheckpointStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
