package com.acme.finance.fpna.headcountplan.preference;

public record PercentHeadcountPlanOverrideAdjuster(double percent) implements HeadcountPlanOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
