package com.acme.finance.fpna.headcountplan.tier;

public record PercentHeadcountPlanSummaryAdjuster(double percent) implements HeadcountPlanSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
