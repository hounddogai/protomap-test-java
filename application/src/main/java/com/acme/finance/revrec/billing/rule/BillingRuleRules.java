package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.List;

public final class BillingRuleRules {
    private BillingRuleRules() {}

    public static BillingRuleValidator defaultBillingRuleValidator() {
        return new BillingRuleValidator(
                new ArrayList<>(List.of(
                        new BillingRulePrincipalRangeRule(2.3, 2567.8),
                        new BillingRuleValueDateRangeRule(16, 255),
                        new BillingRuleRatioRangeRule(0.5, 3959.9),
                        new BillingRuleCodeLengthRule(86400),
                        new BillingRuleAllowedCodeRule(new ArrayList<>(List.of("capped"))))));
    }
}
