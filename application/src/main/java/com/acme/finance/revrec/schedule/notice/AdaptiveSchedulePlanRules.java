package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSchedulePlanRules {
    private AdaptiveSchedulePlanRules() {}

    public static AdaptiveSchedulePlanValidator defaultAdaptiveSchedulePlanValidator() {
        return new AdaptiveSchedulePlanValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSchedulePlanPrincipalRangeRule(3.6, 1923.5),
                        new AdaptiveSchedulePlanCodePrefixRule("REF"),
                        new AdaptiveSchedulePlanCodeLengthRule(86400),
                        new AdaptiveSchedulePlanRequiredNameRule("adaptive schedule plan needs an entry"),
                        new AdaptiveSchedulePlanCurrencyLengthRule(1000),
                        new AdaptiveSchedulePlanValueDateRangeRule(80, 120))));
    }
}
