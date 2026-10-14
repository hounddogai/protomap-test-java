package com.acme.finance.fpna.planversion.adjustment;

public record PlanVersionSlotFloorValueOffsetAdjuster(double weight) implements PlanVersionSlotFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(PlanVersionSlot item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
