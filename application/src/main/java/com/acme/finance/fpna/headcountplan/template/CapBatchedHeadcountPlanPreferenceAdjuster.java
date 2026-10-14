package com.acme.finance.fpna.headcountplan.template;

public record CapBatchedHeadcountPlanPreferenceAdjuster(double cap) implements BatchedHeadcountPlanPreferenceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedHeadcountPlanPreference item, double value) {
        return Math.min(value, cap);
    }
}
