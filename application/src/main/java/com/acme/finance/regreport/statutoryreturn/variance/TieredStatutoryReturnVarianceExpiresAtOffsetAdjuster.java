package com.acme.finance.regreport.statutoryreturn.variance;

public record TieredStatutoryReturnVarianceExpiresAtOffsetAdjuster(
        double weight) implements TieredStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(TieredStatutoryReturnVariance item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
