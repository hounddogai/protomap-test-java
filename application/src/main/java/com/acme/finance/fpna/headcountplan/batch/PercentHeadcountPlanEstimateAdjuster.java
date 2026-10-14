package com.acme.finance.fpna.headcountplan.batch;

public record PercentHeadcountPlanEstimateAdjuster(double percent) implements HeadcountPlanEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
