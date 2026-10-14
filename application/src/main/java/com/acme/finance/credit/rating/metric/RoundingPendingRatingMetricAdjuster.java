package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingRatingMetricAdjuster(double step) implements PendingRatingMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingRatingMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
