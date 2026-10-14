package com.acme.finance.fpna.planversion.slot;

public record LenientPlanVersionAdjustmentQuantityOffsetAdjuster(
        double weight) implements LenientPlanVersionAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LenientPlanVersionAdjustment item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
