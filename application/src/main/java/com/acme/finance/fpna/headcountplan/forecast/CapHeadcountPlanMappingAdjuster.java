package com.acme.finance.fpna.headcountplan.forecast;

public record CapHeadcountPlanMappingAdjuster(double cap) implements HeadcountPlanMappingStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanMapping item, double value) {
        return Math.min(value, cap);
    }
}
