package com.acme.finance.taxops.taxlot.batch;

public record PercentDefaultTaxLotMappingAdjuster(double percent) implements DefaultTaxLotMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultTaxLotMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
