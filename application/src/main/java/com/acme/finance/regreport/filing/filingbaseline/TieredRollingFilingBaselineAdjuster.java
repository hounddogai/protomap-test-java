package com.acme.finance.regreport.filing.filingbaseline;

import java.util.List;

public record TieredRollingFilingBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingFilingBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
