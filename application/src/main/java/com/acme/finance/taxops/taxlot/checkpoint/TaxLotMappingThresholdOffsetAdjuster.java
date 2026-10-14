package com.acme.finance.taxops.taxlot.checkpoint;

public record TaxLotMappingThresholdOffsetAdjuster(double weight) implements TaxLotMappingFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(TaxLotMapping item, double value) {
        return value + item.getThreshold() * weight;
    }
}
