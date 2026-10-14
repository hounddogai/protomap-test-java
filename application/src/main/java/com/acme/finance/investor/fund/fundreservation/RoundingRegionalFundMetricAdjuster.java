package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalFundMetricAdjuster(double step) implements RegionalFundMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalFundMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
