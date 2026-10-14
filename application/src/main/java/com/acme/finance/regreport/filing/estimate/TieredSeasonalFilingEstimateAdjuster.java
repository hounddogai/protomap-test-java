package com.acme.finance.regreport.filing.estimate;

import java.util.List;

public record TieredSeasonalFilingEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalFilingEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalFilingEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
