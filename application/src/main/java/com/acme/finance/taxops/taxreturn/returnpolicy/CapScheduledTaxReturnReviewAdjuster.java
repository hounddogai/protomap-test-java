package com.acme.finance.taxops.taxreturn.returnpolicy;

public record CapScheduledTaxReturnReviewAdjuster(double cap) implements ScheduledTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledTaxReturnReview item, double value) {
        return Math.min(value, cap);
    }
}
