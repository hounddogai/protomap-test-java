package com.acme.finance.taxops.taxlot.variance;

public record PercentTaxLotVarianceAdjuster(double percent) implements TaxLotVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
