package com.acme.finance.credit.exposure.variance;

public record CappedExposureRecordTaxRateOffsetAdjuster(double weight) implements CappedExposureRecordStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(CappedExposureRecord item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
