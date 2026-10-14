package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalPolicyBreachReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalPolicyBreachReviewFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalPolicyBreachReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
