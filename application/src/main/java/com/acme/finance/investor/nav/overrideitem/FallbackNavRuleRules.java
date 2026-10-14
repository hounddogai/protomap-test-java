package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class FallbackNavRuleRules {
    private FallbackNavRuleRules() {}

    public static FallbackNavRuleValidator defaultFallbackNavRuleValidator() {
        return new FallbackNavRuleValidator(
                new ArrayList<>(List.of(
                        new FallbackNavRuleRequiredFiscalPeriodRule("fallback nav rule needs a value"),
                        new FallbackNavRuleInterestRateRangeRule(8.5, 4605.2),
                        new FallbackNavRuleWindowDaysRangeRule(120, 3600),
                        new FallbackNavRuleFiscalPeriodLengthRule(255))));
    }
}
