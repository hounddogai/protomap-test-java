package com.acme.finance.fpna.planversion.profile;

public record CapCappedPlanVersionProfileAdjuster(double cap) implements CappedPlanVersionProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedPlanVersionProfile item, double value) {
        return Math.min(value, cap);
    }
}
