package com.acme.finance.fpna.headcountplan.preference;

public record CapHeadcountPlanPreferenceAdjuster(double cap) implements HeadcountPlanPreferenceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanPreference item, double value) {
        return Math.min(value, cap);
    }
}
