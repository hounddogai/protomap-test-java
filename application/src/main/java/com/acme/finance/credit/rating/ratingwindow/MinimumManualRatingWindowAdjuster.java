package com.acme.finance.credit.rating.ratingwindow;

public record MinimumManualRatingWindowAdjuster(double minimum) implements ManualRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualRatingWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
