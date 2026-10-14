package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public final class DeferralRuleRules {
    private DeferralRuleRules() {}

    public static DeferralRuleValidator defaultDeferralRuleValidator() {
        return new DeferralRuleValidator(
                new ArrayList<>(List.of(
                        new DeferralRuleRequiredSummaryRule("deferral rule needs this field"),
                        new DeferralRuleCodePrefixRule("REF"),
                        new DeferralRuleSummaryLengthRule(32),
                        new DeferralRuleRequiredCodeRule("deferral rule needs an entry"))));
    }
}
