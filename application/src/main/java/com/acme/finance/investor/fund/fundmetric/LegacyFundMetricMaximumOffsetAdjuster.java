package com.acme.finance.investor.fund.fundmetric;

public record LegacyFundMetricMaximumOffsetAdjuster(double weight) implements LegacyFundMetricFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(LegacyFundMetric item, double value) {
        return value + item.getMaximum() * weight;
    }
}
