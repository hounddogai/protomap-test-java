package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public final class AccrualReviewRules {
    private AccrualReviewRules() {}

    public static AccrualReviewValidator defaultAccrualReviewValidator() {
        return new AccrualReviewValidator(
                new ArrayList<>(List.of(
                        new AccrualReviewTitleLengthRule(255),
                        new AccrualReviewRequiredExternalRefRule("accrual review needs an entry"),
                        new AccrualReviewCodePrefixRule("REF"),
                        new AccrualReviewThresholdRangeRule(6.7, 1389.4),
                        new AccrualReviewRequiredTitleRule("accrual review needs an entry"))));
    }
}
