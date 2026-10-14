package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualRatingWindowAdjuster(double step) implements ManualRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualRatingWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
