package com.acme.finance.regreport.statutoryreturn.assignment;

public record StatutoryReturnMappingRateOffsetAdjuster(double weight) implements StatutoryReturnMappingModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnMapping item, double value) {
        return value + item.getRate() * weight;
    }
}
