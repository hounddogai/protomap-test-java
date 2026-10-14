package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public final class RatingBatchRules {
    private RatingBatchRules() {}

    public static RatingBatchValidator defaultRatingBatchValidator() {
        return new RatingBatchValidator(
                new ArrayList<>(List.of(
                        new RatingBatchCodePrefixRule("ACM"),
                        new RatingBatchCountryLengthRule(80),
                        new RatingBatchLabelLengthRule(120))));
    }
}
