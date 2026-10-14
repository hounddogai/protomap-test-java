package com.acme.finance.investor.capitalcall.variance;

public record AdaptiveCapitalCallVarianceQuantityOffsetAdjuster(
        double weight) implements AdaptiveCapitalCallVarianceFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(AdaptiveCapitalCallVariance item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
