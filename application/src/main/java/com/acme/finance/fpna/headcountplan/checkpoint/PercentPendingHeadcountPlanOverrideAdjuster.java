package com.acme.finance.fpna.headcountplan.checkpoint;

public record PercentPendingHeadcountPlanOverrideAdjuster(
        double percent) implements PendingHeadcountPlanOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingHeadcountPlanOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
