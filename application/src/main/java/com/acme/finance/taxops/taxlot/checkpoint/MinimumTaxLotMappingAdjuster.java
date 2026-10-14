package com.acme.finance.taxops.taxlot.checkpoint;

public record MinimumTaxLotMappingAdjuster(double minimum) implements TaxLotMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
