package com.acme.finance.investor.fund.fundreservation;

public record MinimumRegionalFundMetricAdjuster(double minimum) implements RegionalFundMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalFundMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
