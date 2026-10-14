package com.acme.finance.fpna.headcountplan.preference;

public record PercentHeadcountPlanBatchAdjuster(double percent) implements HeadcountPlanBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
