package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public final class RatingTemplateRules {
    private RatingTemplateRules() {}

    public static RatingTemplateValidator defaultRatingTemplateValidator() {
        return new RatingTemplateValidator(
                new ArrayList<>(List.of(
                        new RatingTemplateRequiredTitleRule("rating template needs an entry"),
                        new RatingTemplateAllowedTitleRule(new ArrayList<>()),
                        new RatingTemplateCodePrefixRule("ACM"),
                        new RatingTemplateTitleLengthRule(32))));
    }
}
