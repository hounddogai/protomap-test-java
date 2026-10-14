package com.acme.finance.regreport.submission.tier;

import java.util.List;

public record TieredSubmissionRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SubmissionRollupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SubmissionRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
