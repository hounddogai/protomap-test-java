package com.acme.finance.investor.fund.recorditem;

public record MinimumFundThresholdAdjuster(double minimum) implements FundThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
