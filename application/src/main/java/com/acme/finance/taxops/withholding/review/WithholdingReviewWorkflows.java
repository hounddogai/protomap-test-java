package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingReviewWorkflows {
    private WithholdingReviewWorkflows() {}

    public static WithholdingReviewCoordinator newWithholdingReviewCoordinator(WithholdingReviewStore store, Clock clock) {
        return new WithholdingReviewCoordinator(
                store,
                WithholdingReviewRules.defaultWithholdingReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
