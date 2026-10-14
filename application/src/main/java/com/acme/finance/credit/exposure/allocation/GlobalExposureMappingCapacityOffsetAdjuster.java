package com.acme.finance.credit.exposure.allocation;

public record GlobalExposureMappingCapacityOffsetAdjuster(double weight) implements GlobalExposureMappingFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(GlobalExposureMapping item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
