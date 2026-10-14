package com.acme.finance.regreport.statutoryreturn.digest;

public record RegionalStatutoryReturnTargetCeilingOffsetAdjuster(
        double weight) implements RegionalStatutoryReturnTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(RegionalStatutoryReturnTarget item, double value) {
        return value + item.getCeiling() * weight;
    }
}
