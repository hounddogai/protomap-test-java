package com.acme.finance.credit.rating.ratingwindow;

public record MinimumLenientRatingWindowAdjuster(double minimum) implements LenientRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientRatingWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
