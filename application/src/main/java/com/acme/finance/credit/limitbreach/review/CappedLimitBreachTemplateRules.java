package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public final class CappedLimitBreachTemplateRules {
    private CappedLimitBreachTemplateRules() {}

    public static CappedLimitBreachTemplateValidator defaultCappedLimitBreachTemplateValidator() {
        return new CappedLimitBreachTemplateValidator(
                new ArrayList<>(List.of(
                        new CappedLimitBreachTemplateAllowedSummaryRule(new ArrayList<>(List.of("weighted", "weighted"))),
                        new CappedLimitBreachTemplateCodePrefixRule("Q"),
                        new CappedLimitBreachTemplateRequiredSourceRule("capped limit breach template needs a value"),
                        new CappedLimitBreachTemplatePinnedGuardRule(7.5),
                        new CappedLimitBreachTemplateValueDateRangeRule(80, 3600))));
    }
}
