package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedSpendLimitReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedSpendLimitReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
