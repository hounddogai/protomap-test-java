package com.acme.finance.regreport.statutoryreturn.cycle;

public record ManualStatutoryReturnEstimateRateOffsetAdjuster(
        double weight) implements ManualStatutoryReturnEstimateModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ManualStatutoryReturnEstimate item, double value) {
        return value + item.getRate() * weight;
    }
}
