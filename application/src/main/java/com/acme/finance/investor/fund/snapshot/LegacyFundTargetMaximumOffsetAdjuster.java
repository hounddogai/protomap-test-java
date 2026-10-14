package com.acme.finance.investor.fund.snapshot;

public record LegacyFundTargetMaximumOffsetAdjuster(double weight) implements LegacyFundTargetFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(LegacyFundTarget item, double value) {
        return value + item.getMaximum() * weight;
    }
}
