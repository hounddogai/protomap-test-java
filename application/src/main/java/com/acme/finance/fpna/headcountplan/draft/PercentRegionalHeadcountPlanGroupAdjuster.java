package com.acme.finance.fpna.headcountplan.draft;

public record PercentRegionalHeadcountPlanGroupAdjuster(double percent) implements RegionalHeadcountPlanGroupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalHeadcountPlanGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
