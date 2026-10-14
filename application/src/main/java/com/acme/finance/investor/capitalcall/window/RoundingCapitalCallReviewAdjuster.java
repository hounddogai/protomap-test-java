package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallReviewAdjuster(double step) implements CapitalCallReviewAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
