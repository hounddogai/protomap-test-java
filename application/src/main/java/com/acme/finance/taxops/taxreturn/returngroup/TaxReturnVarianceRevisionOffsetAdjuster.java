package com.acme.finance.taxops.taxreturn.returngroup;

public record TaxReturnVarianceRevisionOffsetAdjuster(double weight) implements TaxReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(TaxReturnVariance item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
