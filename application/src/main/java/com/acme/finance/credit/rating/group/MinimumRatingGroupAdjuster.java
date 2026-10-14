package com.acme.finance.credit.rating.group;

public record MinimumRatingGroupAdjuster(double minimum) implements RatingGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
