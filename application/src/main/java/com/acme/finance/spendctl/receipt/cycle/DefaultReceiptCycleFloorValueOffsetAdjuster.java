package com.acme.finance.spendctl.receipt.cycle;

public record DefaultReceiptCycleFloorValueOffsetAdjuster(double weight) implements DefaultReceiptCycleModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(DefaultReceiptCycle item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
