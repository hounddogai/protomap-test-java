package com.acme.finance.taxops.taxlot.cycle;

public record PercentTaxLotRecordAdjuster(double percent) implements TaxLotRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
