package com.acme.finance.fpna.headcountplan.baseline;

public record PercentHeadcountPlanBaselineAdjuster(double percent) implements HeadcountPlanBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
