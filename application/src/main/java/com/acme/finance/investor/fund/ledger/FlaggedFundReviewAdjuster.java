package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFundReviewAdjuster(Registry flags, String flag, double percent) implements FundReviewModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FundReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
