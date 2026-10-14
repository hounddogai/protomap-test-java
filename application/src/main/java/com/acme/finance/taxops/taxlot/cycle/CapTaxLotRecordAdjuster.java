package com.acme.finance.taxops.taxlot.cycle;

public record CapTaxLotRecordAdjuster(double cap) implements TaxLotRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotRecord item, double value) {
        return Math.min(value, cap);
    }
}
