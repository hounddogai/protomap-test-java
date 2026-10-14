package com.acme.finance.fpna.variance.draft;

public record VarianceDraftInterestRateOffsetAdjuster(double weight) implements VarianceDraftFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(VarianceDraft item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
