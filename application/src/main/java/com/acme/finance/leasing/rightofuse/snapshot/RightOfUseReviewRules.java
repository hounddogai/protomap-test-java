package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseReviewRules {
    private RightOfUseReviewRules() {}

    public static RightOfUseReviewValidator defaultRightOfUseReviewValidator() {
        return new RightOfUseReviewValidator(
                new ArrayList<>(List.of(
                        new RightOfUseReviewCapacityRangeRule(80, 1000),
                        new RightOfUseReviewSummaryLengthRule(32),
                        new RightOfUseReviewRequiredSummaryRule("right of use review needs a value"),
                        new RightOfUseReviewRequiredTitleRule("right of use review needs an entry"))));
    }
}
