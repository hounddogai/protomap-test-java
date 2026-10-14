package com.acme.finance.regreport.filing.score;

import java.util.List;

public record TieredFilingEstimateAdjuster(List<Double> bounds, List<Double> rates) implements FilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
