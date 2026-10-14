package com.acme.finance.regreport.statutoryreturn.group;

public record StatutoryReturnTargetFxRateOffsetAdjuster(double weight) implements StatutoryReturnTargetModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnTarget item, double value) {
        return value + item.getFxRate() * weight;
    }
}
