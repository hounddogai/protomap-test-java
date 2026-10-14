package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnRuleRules {
    private TaxReturnRuleRules() {}

    public static TaxReturnRuleValidator defaultTaxReturnRuleValidator() {
        return new TaxReturnRuleValidator(
                new ArrayList<>(List.of(
                        new TaxReturnRuleCodePrefixRule("Q"),
                        new TaxReturnRuleRequiredChannelRule("tax return rule needs this field"),
                        new TaxReturnRuleAllowedCodeRule(new ArrayList<>(List.of("rolling", "weighted", "pending"))),
                        new TaxReturnRuleRequiredCodeRule("tax return rule needs an entry"),
                        new TaxReturnRuleLabelLengthRule(86400),
                        new TaxReturnRuleChannelLengthRule(64))));
    }
}
