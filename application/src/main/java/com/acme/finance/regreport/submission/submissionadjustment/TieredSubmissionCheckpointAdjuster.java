package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;

public record TieredSubmissionCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SubmissionCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SubmissionCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
