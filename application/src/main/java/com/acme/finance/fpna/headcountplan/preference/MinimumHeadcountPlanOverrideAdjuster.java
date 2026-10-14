package com.acme.finance.fpna.headcountplan.preference;

public record MinimumHeadcountPlanOverrideAdjuster(double minimum) implements HeadcountPlanOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
