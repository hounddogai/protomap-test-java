package com.acme.finance.investor.commitment.mapping;

public record GlobalCommitmentMappingFxRateOffsetAdjuster(double weight) implements GlobalCommitmentMappingStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(GlobalCommitmentMapping item, double value) {
        return value + item.getFxRate() * weight;
    }
}
