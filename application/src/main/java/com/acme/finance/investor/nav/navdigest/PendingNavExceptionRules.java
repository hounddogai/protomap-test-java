package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.List;

public final class PendingNavExceptionRules {
    private PendingNavExceptionRules() {}

    public static PendingNavExceptionValidator defaultPendingNavExceptionValidator() {
        return new PendingNavExceptionValidator(
                new ArrayList<>(List.of(
                        new PendingNavExceptionGraceDaysRangeRule(16, 64),
                        new PendingNavExceptionRequiredTitleRule("pending nav exception needs a value"),
                        new PendingNavExceptionRequiredReviewerRule("pending nav exception needs a value"),
                        new PendingNavExceptionAllowedReviewerRule(new ArrayList<>(List.of("fallback"))))));
    }
}
