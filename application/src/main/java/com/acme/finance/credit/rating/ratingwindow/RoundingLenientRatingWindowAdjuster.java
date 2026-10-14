package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientRatingWindowAdjuster(double step) implements LenientRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientRatingWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
