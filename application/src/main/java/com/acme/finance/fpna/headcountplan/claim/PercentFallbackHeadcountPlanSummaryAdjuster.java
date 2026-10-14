package com.acme.finance.fpna.headcountplan.claim;

public record PercentFallbackHeadcountPlanSummaryAdjuster(
        double percent) implements FallbackHeadcountPlanSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackHeadcountPlanSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
