package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCreditLineReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements CreditLineReviewModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CreditLineReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
