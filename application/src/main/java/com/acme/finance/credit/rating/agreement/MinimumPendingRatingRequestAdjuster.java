package com.acme.finance.credit.rating.agreement;

public record MinimumPendingRatingRequestAdjuster(double minimum) implements PendingRatingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingRatingRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
