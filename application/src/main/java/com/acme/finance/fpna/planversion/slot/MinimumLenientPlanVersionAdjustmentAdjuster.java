package com.acme.finance.fpna.planversion.slot;

public record MinimumLenientPlanVersionAdjustmentAdjuster(
        double minimum) implements LenientPlanVersionAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientPlanVersionAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
