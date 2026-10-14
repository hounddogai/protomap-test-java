package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedRatingMilestoneAdjuster(double step) implements CappedRatingMilestoneStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedRatingMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
