package com.acme.finance.fpna.headcountplan.assignment;

public record PercentAdaptiveHeadcountPlanCheckpointAdjuster(
        double percent) implements AdaptiveHeadcountPlanCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveHeadcountPlanCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
