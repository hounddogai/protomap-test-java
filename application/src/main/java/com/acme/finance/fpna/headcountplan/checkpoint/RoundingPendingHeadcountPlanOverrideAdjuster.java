package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingHeadcountPlanOverrideAdjuster(
        double step) implements PendingHeadcountPlanOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingHeadcountPlanOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
