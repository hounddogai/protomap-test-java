package com.acme.finance.regreport.statutoryreturn.score;

public record PrimaryStatutoryReturnVarianceWeightOffsetAdjuster(
        double weight) implements PrimaryStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnVariance item, double value) {
        return value + item.getWeight() * weight;
    }
}
