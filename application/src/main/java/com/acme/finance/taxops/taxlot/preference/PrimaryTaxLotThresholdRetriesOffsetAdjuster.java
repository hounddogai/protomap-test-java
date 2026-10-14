package com.acme.finance.taxops.taxlot.preference;

public record PrimaryTaxLotThresholdRetriesOffsetAdjuster(double weight) implements PrimaryTaxLotThresholdStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(PrimaryTaxLotThreshold item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
