package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingReviewRules {
    private WithholdingReviewRules() {}

    public static WithholdingReviewValidator defaultWithholdingReviewValidator() {
        return new WithholdingReviewValidator(
                new ArrayList<>(List.of(
                        new WithholdingReviewExternalRefLengthRule(16),
                        new WithholdingReviewCreatedAtRangeRule(16, 86400),
                        new WithholdingReviewAllowedLabelRule(new ArrayList<>()),
                        new WithholdingReviewWindowDaysRangeRule(255, 1000),
                        new WithholdingReviewLabelLengthRule(64),
                        new WithholdingReviewRequiredOwnerIdRule("withholding review needs an entry"))));
    }
}
