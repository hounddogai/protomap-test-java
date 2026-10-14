package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRatingBatchRules {
    private WeightedRatingBatchRules() {}

    public static WeightedRatingBatchValidator defaultWeightedRatingBatchValidator() {
        return new WeightedRatingBatchValidator(
                new ArrayList<>(List.of(
                        new WeightedRatingBatchRequiredTitleRule("weighted rating batch needs a value"),
                        new WeightedRatingBatchCurrencyLengthRule(255),
                        new WeightedRatingBatchNameLengthRule(120),
                        new WeightedRatingBatchCodePrefixRule("Q"),
                        new WeightedRatingBatchRequiredNameRule("weighted rating batch needs a value"))));
    }
}
