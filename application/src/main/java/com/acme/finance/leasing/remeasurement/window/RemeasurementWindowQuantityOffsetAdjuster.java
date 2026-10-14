package com.acme.finance.leasing.remeasurement.window;

public record RemeasurementWindowQuantityOffsetAdjuster(double weight) implements RemeasurementWindowModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(RemeasurementWindow item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
