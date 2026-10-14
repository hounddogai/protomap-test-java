package com.acme.finance.investor.fund.target;

public record MinimumFundMappingAdjuster(double minimum) implements FundMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
