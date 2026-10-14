package com.acme.finance.fpna.headcountplan.planbundle;

public record PercentHeadcountPlanGroupAdjuster(double percent) implements HeadcountPlanGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
