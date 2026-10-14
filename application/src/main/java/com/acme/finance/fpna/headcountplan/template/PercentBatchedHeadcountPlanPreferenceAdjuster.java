package com.acme.finance.fpna.headcountplan.template;

public record PercentBatchedHeadcountPlanPreferenceAdjuster(
        double percent) implements BatchedHeadcountPlanPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedHeadcountPlanPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
