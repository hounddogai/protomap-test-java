package com.acme.finance.fpna.planversion.slot;

public record CapLenientPlanVersionAdjustmentAdjuster(double cap) implements LenientPlanVersionAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientPlanVersionAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
