package com.acme.finance.credit.rating.group;

public record MinimumRatingSummaryAdjuster(double minimum) implements RatingSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
