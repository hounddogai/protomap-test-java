package com.acme.finance.fpna.headcountplan.planbundle;

public record CapHeadcountPlanGroupAdjuster(double cap) implements HeadcountPlanGroupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanGroup item, double value) {
        return Math.min(value, cap);
    }
}
