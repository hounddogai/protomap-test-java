package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCapitalCallReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements CapitalCallReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CapitalCallReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
