package com.acme.finance.leasing.remeasurement.allocation;

public record RemeasurementAllocationQuantityOffsetAdjuster(double weight) implements RemeasurementAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(RemeasurementAllocation item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
