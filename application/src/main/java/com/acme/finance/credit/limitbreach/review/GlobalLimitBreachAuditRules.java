package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLimitBreachAuditRules {
    private GlobalLimitBreachAuditRules() {}

    public static GlobalLimitBreachAuditValidator defaultGlobalLimitBreachAuditValidator() {
        return new GlobalLimitBreachAuditValidator(
                new ArrayList<>(List.of(
                        new GlobalLimitBreachAuditTenorDaysRangeRule(1000, 3600),
                        new GlobalLimitBreachAuditCodePrefixRule("ACM"),
                        new GlobalLimitBreachAuditRequiredEntityCodeRule("global limit breach audit needs a value"))));
    }
}
