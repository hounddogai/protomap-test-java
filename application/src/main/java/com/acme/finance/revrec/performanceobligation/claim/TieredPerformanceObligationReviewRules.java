package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public final class TieredPerformanceObligationReviewRules {
    private TieredPerformanceObligationReviewRules() {}

    public static TieredPerformanceObligationReviewValidator defaultTieredPerformanceObligationReviewValidator() {
        return new TieredPerformanceObligationReviewValidator(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationReviewAllowedCodeRule(
                                new ArrayList<>(List.of("global", "legacy", "pending"))),
                        new TieredPerformanceObligationReviewTitleLengthRule(80),
                        new TieredPerformanceObligationReviewNotesLengthRule(255),
                        new TieredPerformanceObligationReviewRequiredTitleRule(
                                "tiered performance obligation review needs an entry"),
                        new TieredPerformanceObligationReviewRequiredPhoneRule(
                                "tiered performance obligation review needs an entry"))));
    }
}
