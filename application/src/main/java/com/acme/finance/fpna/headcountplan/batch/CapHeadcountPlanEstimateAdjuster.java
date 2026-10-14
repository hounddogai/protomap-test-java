package com.acme.finance.fpna.headcountplan.batch;

public record CapHeadcountPlanEstimateAdjuster(double cap) implements HeadcountPlanEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanEstimate item, double value) {
        return Math.min(value, cap);
    }
}
