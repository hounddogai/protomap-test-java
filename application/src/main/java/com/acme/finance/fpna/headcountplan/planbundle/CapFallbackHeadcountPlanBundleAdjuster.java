package com.acme.finance.fpna.headcountplan.planbundle;

public record CapFallbackHeadcountPlanBundleAdjuster(double cap) implements FallbackHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackHeadcountPlanBundle item, double value) {
        return Math.min(value, cap);
    }
}
