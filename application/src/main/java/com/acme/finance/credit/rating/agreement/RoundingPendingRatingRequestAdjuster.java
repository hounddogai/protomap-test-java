package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingRatingRequestAdjuster(double step) implements PendingRatingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingRatingRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
