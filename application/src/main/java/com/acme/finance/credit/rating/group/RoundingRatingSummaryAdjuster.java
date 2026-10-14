package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingSummaryAdjuster(double step) implements RatingSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
