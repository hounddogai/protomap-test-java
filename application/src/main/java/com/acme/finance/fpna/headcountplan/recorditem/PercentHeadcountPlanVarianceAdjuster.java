package com.acme.finance.fpna.headcountplan.recorditem;

public record PercentHeadcountPlanVarianceAdjuster(double percent) implements HeadcountPlanVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
