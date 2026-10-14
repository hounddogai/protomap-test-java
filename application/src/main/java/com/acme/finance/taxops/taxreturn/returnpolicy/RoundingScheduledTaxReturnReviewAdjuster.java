package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledTaxReturnReviewAdjuster(double step) implements ScheduledTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledTaxReturnReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
