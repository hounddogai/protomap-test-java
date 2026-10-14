package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationRuleRules {
    private AmortizationRuleRules() {}

    public static AmortizationRuleValidator defaultAmortizationRuleValidator() {
        return new AmortizationRuleValidator(
                new ArrayList<>(List.of(
                        new AmortizationRuleContactEmailLengthRule(64),
                        new AmortizationRuleRequiredTitleRule("amortization rule needs an entry"),
                        new AmortizationRuleCodePrefixRule("Q"),
                        new AmortizationRuleTitleLengthRule(80),
                        new AmortizationRuleFxRateRangeRule(1.9, 1407.8))));
    }
}
