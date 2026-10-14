package com.acme.finance.investor.capitalcall.rule;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallRuleRules {
    private CapitalCallRuleRules() {}

    public static CapitalCallRuleValidator defaultCapitalCallRuleValidator() {
        return new CapitalCallRuleValidator(
                new ArrayList<>(List.of(
                        new CapitalCallRuleRequiredLabelRule("capital call rule needs a value"),
                        new CapitalCallRuleRequiredCodeRule("capital call rule needs an entry"),
                        new CapitalCallRuleAllowedReviewerRule(new ArrayList<>(List.of("strict"))),
                        new CapitalCallRuleLedgerCodeLengthRule(120))));
    }
}
