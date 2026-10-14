package com.acme.finance.credit.rating.entry;

public record MinimumRatingEntryAdjuster(double minimum) implements RatingEntryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
