package com.acme.finance.fpna.headcountplan.checkpoint;

public record MinimumPendingHeadcountPlanCheckpointAdjuster(
        double minimum) implements PendingHeadcountPlanCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingHeadcountPlanCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
