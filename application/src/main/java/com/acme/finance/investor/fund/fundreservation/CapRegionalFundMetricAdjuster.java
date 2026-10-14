package com.acme.finance.investor.fund.fundreservation;

public record CapRegionalFundMetricAdjuster(double cap) implements RegionalFundMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalFundMetric item, double value) {
        return Math.min(value, cap);
    }
}
