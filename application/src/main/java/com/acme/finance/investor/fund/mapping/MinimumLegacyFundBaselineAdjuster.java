package com.acme.finance.investor.fund.mapping;

public record MinimumLegacyFundBaselineAdjuster(double minimum) implements LegacyFundBaselineStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyFundBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
