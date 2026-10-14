package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.List;

public final class RatingQuotaRules {
    private RatingQuotaRules() {}

    public static RatingQuotaValidator defaultRatingQuotaValidator() {
        return new RatingQuotaValidator(
                new ArrayList<>(List.of(
                        new RatingQuotaTitleLengthRule(16),
                        new RatingQuotaGlAccountLengthRule(80),
                        new RatingQuotaRequiredGlAccountRule("rating quota needs an entry"),
                        new RatingQuotaAllowedTitleRule(new ArrayList<>(List.of("scheduled", "manual"))),
                        new RatingQuotaCodePrefixRule("OPS"),
                        new RatingQuotaRequiredCodeRule("rating quota needs an entry"))));
    }
}
