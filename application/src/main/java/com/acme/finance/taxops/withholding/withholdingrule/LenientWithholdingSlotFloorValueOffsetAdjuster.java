package com.acme.finance.taxops.withholding.withholdingrule;

public record LenientWithholdingSlotFloorValueOffsetAdjuster(double weight) implements LenientWithholdingSlotModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(LenientWithholdingSlot item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
