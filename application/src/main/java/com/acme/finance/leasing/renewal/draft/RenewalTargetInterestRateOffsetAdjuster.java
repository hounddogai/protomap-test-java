package com.acme.finance.leasing.renewal.draft;

public record RenewalTargetInterestRateOffsetAdjuster(double weight) implements RenewalTargetFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(RenewalTarget item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
