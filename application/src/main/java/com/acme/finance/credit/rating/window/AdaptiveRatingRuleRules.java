package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingRuleRules {
    private AdaptiveRatingRuleRules() {}

    public static AdaptiveRatingRuleValidator defaultAdaptiveRatingRuleValidator() {
        return new AdaptiveRatingRuleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRatingRuleLabelLengthRule(1000),
                        new AdaptiveRatingRuleEntityCodeLengthRule(1000),
                        new AdaptiveRatingRuleAllowedEntityCodeRule(new ArrayList<>()),
                        new AdaptiveRatingRuleRequiredEntityCodeRule("adaptive rating rule needs this field"))));
    }
}
