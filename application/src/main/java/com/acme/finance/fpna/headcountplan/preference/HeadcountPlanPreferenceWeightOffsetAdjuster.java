package com.acme.finance.fpna.headcountplan.preference;

public record HeadcountPlanPreferenceWeightOffsetAdjuster(double weight) implements HeadcountPlanPreferenceModifier {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanPreference item, double value) {
        return value + item.getWeight() * weight;
    }
}
