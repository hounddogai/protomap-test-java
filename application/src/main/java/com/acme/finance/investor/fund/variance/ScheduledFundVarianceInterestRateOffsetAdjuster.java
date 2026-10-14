package com.acme.finance.investor.fund.variance;

public record ScheduledFundVarianceInterestRateOffsetAdjuster(double weight) implements ScheduledFundVarianceFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(ScheduledFundVariance item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
