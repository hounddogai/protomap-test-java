package com.acme.finance.investor.fund.variance;

import java.util.List;

public record TieredScheduledFundVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledFundVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledFundVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
