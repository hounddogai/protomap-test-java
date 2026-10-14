package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public final class RatingBundleRules {
    private RatingBundleRules() {}

    public static RatingBundleValidator defaultRatingBundleValidator() {
        return new RatingBundleValidator(
                new ArrayList<>(List.of(
                        new RatingBundleRequiredCodeRule("rating bundle needs an entry"),
                        new RatingBundleApprovedGuardRule(3600),
                        new RatingBundleNameLengthRule(3600),
                        new RatingBundleAllowedFiscalPeriodRule(new ArrayList<>(List.of("tiered", "regional", "rolling"))))));
    }
}
