package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public final class BatchedValidationReviewRules {
    private BatchedValidationReviewRules() {}

    public static BatchedValidationReviewValidator defaultBatchedValidationReviewValidator() {
        return new BatchedValidationReviewValidator(
                new ArrayList<>(List.of(
                        new BatchedValidationReviewAllowedSegmentRule(new ArrayList<>(List.of("rolling", "lenient"))),
                        new BatchedValidationReviewCodeLengthRule(80),
                        new BatchedValidationReviewCodePrefixRule("X"),
                        new BatchedValidationReviewDiscountRangeRule(4.2, 4052.5),
                        new BatchedValidationReviewTagsLimitRule(32, new ArrayList<>(List.of("global", "global", "manual"))),
                        new BatchedValidationReviewLabelLengthRule(80))));
    }
}
