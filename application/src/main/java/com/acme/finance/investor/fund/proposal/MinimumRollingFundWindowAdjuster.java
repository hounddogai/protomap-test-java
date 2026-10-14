package com.acme.finance.investor.fund.proposal;

public record MinimumRollingFundWindowAdjuster(double minimum) implements RollingFundWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingFundWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
