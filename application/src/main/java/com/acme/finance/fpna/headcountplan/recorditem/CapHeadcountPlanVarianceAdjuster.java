package com.acme.finance.fpna.headcountplan.recorditem;

public record CapHeadcountPlanVarianceAdjuster(double cap) implements HeadcountPlanVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanVariance item, double value) {
        return Math.min(value, cap);
    }
}
