package com.acme.finance.taxops.taxlot.batch;

public record DefaultTaxLotMappingCeilingOffsetAdjuster(double weight) implements DefaultTaxLotMappingModifier {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(DefaultTaxLotMapping item, double value) {
        return value + item.getCeiling() * weight;
    }
}
