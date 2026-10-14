package com.acme.finance.regreport.statutoryreturn.metric;

public record StatutoryReturnVarianceQuantityOffsetAdjuster(double weight) implements StatutoryReturnVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnVariance item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
