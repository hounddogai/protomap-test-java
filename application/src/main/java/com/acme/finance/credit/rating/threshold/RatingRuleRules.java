package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public final class RatingRuleRules {
    private RatingRuleRules() {}

    public static RatingRuleValidator defaultRatingRuleValidator() {
        return new RatingRuleValidator(
                new ArrayList<>(List.of(
                        new RatingRuleRequiredSummaryRule("rating rule needs an entry"),
                        new RatingRuleRatioRangeRule(7.3, 1637.5),
                        new RatingRuleSegmentLengthRule(1000),
                        new RatingRuleRequiredNameRule("rating rule needs a value"),
                        new RatingRuleAllowedNameRule(new ArrayList<>(List.of("rolling"))),
                        new RatingRuleCodePrefixRule("X"))));
    }
}
