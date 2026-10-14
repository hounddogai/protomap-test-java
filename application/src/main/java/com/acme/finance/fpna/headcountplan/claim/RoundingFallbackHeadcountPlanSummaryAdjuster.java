package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackHeadcountPlanSummaryAdjuster(
        double step) implements FallbackHeadcountPlanSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackHeadcountPlanSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
