package com.acme.finance.fpna.headcountplan.planbundle;

public record MinimumFallbackHeadcountPlanBundleAdjuster(
        double minimum) implements FallbackHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackHeadcountPlanBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
