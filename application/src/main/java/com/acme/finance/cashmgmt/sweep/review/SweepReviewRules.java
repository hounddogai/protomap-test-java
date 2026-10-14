package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public final class SweepReviewRules {
    private SweepReviewRules() {}

    public static SweepReviewValidator defaultSweepReviewValidator() {
        return new SweepReviewValidator(
                new ArrayList<>(List.of(
                        new SweepReviewFloorValueRangeRule(9.3, 653.5),
                        new SweepReviewTitleLengthRule(3600),
                        new SweepReviewCodeLengthRule(80),
                        new SweepReviewRequiredTitleRule("sweep review needs this field"))));
    }
}
