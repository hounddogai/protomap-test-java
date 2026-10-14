package com.acme.finance.taxops.filing.adjustment;

public record FilingAdjustmentQuantityOffsetAdjuster(double weight) implements FilingAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(FilingAdjustment item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
