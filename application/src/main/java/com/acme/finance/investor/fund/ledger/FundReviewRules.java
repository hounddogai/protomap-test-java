package com.acme.finance.investor.fund.ledger;

import java.util.ArrayList;
import java.util.List;

public final class FundReviewRules {
    private FundReviewRules() {}

    public static FundReviewValidator defaultFundReviewValidator() {
        return new FundReviewValidator(
                new ArrayList<>(List.of(
                        new FundReviewBatchSizeRangeRule(255, 86400),
                        new FundReviewRequiredNotesRule("fund review needs an entry"),
                        new FundReviewRequiredCodeRule("fund review needs this field"))));
    }
}
