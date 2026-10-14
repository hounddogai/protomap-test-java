package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLimitBreachReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements LimitBreachReviewStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LimitBreachReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
