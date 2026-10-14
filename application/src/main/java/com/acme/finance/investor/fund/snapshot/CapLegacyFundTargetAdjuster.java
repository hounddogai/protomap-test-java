package com.acme.finance.investor.fund.snapshot;

public record CapLegacyFundTargetAdjuster(double cap) implements LegacyFundTargetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyFundTarget item, double value) {
        return Math.min(value, cap);
    }
}
