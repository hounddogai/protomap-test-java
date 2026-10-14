package com.acme.finance.fpna.headcountplan.forecast;

public record PercentHeadcountPlanMappingAdjuster(double percent) implements HeadcountPlanMappingStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
