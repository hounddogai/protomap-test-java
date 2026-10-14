package com.acme.finance.taxops.taxreturn.summary;

public record TaxReturnBaselineExposureOffsetAdjuster(double weight) implements TaxReturnBaselineStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(TaxReturnBaseline item, double value) {
        return value + item.getExposure() * weight;
    }
}
