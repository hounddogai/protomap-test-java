package com.acme.finance.fpna.headcountplan.claim;

public record MinimumFallbackHeadcountPlanSummaryAdjuster(
        double minimum) implements FallbackHeadcountPlanSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackHeadcountPlanSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
