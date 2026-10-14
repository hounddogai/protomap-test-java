package com.acme.finance.taxops.nexus.overrideitem;

public record BatchedNexusProfileInterestRateOffsetAdjuster(double weight) implements BatchedNexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(BatchedNexusProfile item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
