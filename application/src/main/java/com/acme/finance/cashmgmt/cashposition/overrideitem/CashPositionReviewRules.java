package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionReviewRules {
    private CashPositionReviewRules() {}

    public static CashPositionReviewValidator defaultCashPositionReviewValidator() {
        return new CashPositionReviewValidator(
                new ArrayList<>(List.of(
                        new CashPositionReviewCodePrefixRule("Q"),
                        new CashPositionReviewCostRangeRule(8.4, 4074.1),
                        new CashPositionReviewChannelLengthRule(32),
                        new CashPositionReviewWeightRangeRule(9.6, 1907.0),
                        new CashPositionReviewTitleLengthRule(80),
                        new CashPositionReviewRequiredChannelRule("cash position review needs this field"))));
    }
}
