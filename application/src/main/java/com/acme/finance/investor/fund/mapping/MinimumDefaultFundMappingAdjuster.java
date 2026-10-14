package com.acme.finance.investor.fund.mapping;

public record MinimumDefaultFundMappingAdjuster(double minimum) implements DefaultFundMappingStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultFundMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
