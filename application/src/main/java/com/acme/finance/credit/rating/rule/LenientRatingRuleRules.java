package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public final class LenientRatingRuleRules {
    private LenientRatingRuleRules() {}

    public static LenientRatingRuleValidator defaultLenientRatingRuleValidator() {
        return new LenientRatingRuleValidator(
                new ArrayList<>(List.of(
                        new LenientRatingRuleMinimumRangeRule(6.5, 2144.2),
                        new LenientRatingRuleTimezoneLengthRule(1000),
                        new LenientRatingRuleRequiredTimezoneRule("lenient rating rule needs an entry"))));
    }
}
