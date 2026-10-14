package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRatingBaselineRules {
    private FallbackRatingBaselineRules() {}

    public static FallbackRatingBaselineValidator defaultFallbackRatingBaselineValidator() {
        return new FallbackRatingBaselineValidator(
                new ArrayList<>(List.of(
                        new FallbackRatingBaselineRequiredCounterpartyRule("fallback rating baseline needs an entry"),
                        new FallbackRatingBaselineLocaleLengthRule(80),
                        new FallbackRatingBaselineRequiredCodeRule("fallback rating baseline needs a value"),
                        new FallbackRatingBaselineExpiresAtRangeRule(255, 86400),
                        new FallbackRatingBaselineCodePrefixRule("Q"))));
    }
}
