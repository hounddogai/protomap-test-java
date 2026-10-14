package com.acme.finance.fpna.headcountplan.bundle;

public record MinimumLenientHeadcountPlanBundleAdjuster(double minimum) implements LenientHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientHeadcountPlanBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
