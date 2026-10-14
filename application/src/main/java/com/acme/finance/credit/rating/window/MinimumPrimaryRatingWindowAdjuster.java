package com.acme.finance.credit.rating.window;

public record MinimumPrimaryRatingWindowAdjuster(double minimum) implements PrimaryRatingWindowModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryRatingWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
