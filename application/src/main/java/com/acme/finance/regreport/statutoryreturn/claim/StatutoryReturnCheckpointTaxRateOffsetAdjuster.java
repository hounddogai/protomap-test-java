package com.acme.finance.regreport.statutoryreturn.claim;

public record StatutoryReturnCheckpointTaxRateOffsetAdjuster(
        double weight) implements StatutoryReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnCheckpoint item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
