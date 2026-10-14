package com.acme.finance.taxops.taxlot.checkpoint;

public record CapTaxLotMappingAdjuster(double cap) implements TaxLotMappingFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotMapping item, double value) {
        return Math.min(value, cap);
    }
}
