package com.acme.finance.regreport.submission.exception;

import java.util.List;

public record TieredScheduledSubmissionProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledSubmissionProfileFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledSubmissionProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
