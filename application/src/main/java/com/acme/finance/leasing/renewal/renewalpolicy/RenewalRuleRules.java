package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class RenewalRuleRules {
    private RenewalRuleRules() {}

    public static RenewalRuleValidator defaultRenewalRuleValidator() {
        return new RenewalRuleValidator(
                new ArrayList<>(List.of(
                        new RenewalRuleNameLengthRule(64),
                        new RenewalRuleCurrencyLengthRule(32),
                        new RenewalRuleRequiredCodeRule("renewal rule needs a value"),
                        new RenewalRuleAllowedNameRule(new ArrayList<>(List.of("lenient", "strict", "pending"))),
                        new RenewalRuleLabelLengthRule(80),
                        new RenewalRuleCodeLengthRule(3600))));
    }
}
