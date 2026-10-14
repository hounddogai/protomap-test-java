package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCapitalCallReviewRules {
    private BatchedCapitalCallReviewRules() {}

    public static BatchedCapitalCallReviewValidator defaultBatchedCapitalCallReviewValidator() {
        return new BatchedCapitalCallReviewValidator(
                new ArrayList<>(List.of(
                        new BatchedCapitalCallReviewCategoryLengthRule(64),
                        new BatchedCapitalCallReviewRequiredCategoryRule("batched capital call review needs an entry"),
                        new BatchedCapitalCallReviewRequiredTitleRule("batched capital call review needs a value"))));
    }
}
