package com.acme.finance.fpna.headcountplan.preference;

public record CapHeadcountPlanOverrideAdjuster(double cap) implements HeadcountPlanOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanOverride item, double value) {
        return Math.min(value, cap);
    }
}
