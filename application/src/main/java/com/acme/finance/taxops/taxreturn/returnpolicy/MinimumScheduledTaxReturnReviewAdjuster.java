package com.acme.finance.taxops.taxreturn.returnpolicy;

public record MinimumScheduledTaxReturnReviewAdjuster(double minimum) implements ScheduledTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledTaxReturnReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
