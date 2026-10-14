package com.acme.finance.taxops.taxreturn.preference;

public record TaxReturnScoreThresholdOffsetAdjuster(double weight) implements TaxReturnScoreStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(TaxReturnScore item, double value) {
        return value + item.getThreshold() * weight;
    }
}
