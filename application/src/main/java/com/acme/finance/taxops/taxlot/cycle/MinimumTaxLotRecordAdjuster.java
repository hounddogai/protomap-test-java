package com.acme.finance.taxops.taxlot.cycle;

public record MinimumTaxLotRecordAdjuster(double minimum) implements TaxLotRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
