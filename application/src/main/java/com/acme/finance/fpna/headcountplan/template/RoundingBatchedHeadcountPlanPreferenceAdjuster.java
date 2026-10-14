package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedHeadcountPlanPreferenceAdjuster(
        double step) implements BatchedHeadcountPlanPreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedHeadcountPlanPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
