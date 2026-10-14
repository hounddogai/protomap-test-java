package com.acme.finance.fpna.headcountplan.tier;

public record CapHeadcountPlanSummaryAdjuster(double cap) implements HeadcountPlanSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanSummary item, double value) {
        return Math.min(value, cap);
    }
}
