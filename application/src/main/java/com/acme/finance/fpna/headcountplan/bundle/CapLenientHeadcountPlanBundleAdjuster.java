package com.acme.finance.fpna.headcountplan.bundle;

public record CapLenientHeadcountPlanBundleAdjuster(double cap) implements LenientHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientHeadcountPlanBundle item, double value) {
        return Math.min(value, cap);
    }
}
