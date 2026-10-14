package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public final class PendingPoolRuleRules {
    private PendingPoolRuleRules() {}

    public static PendingPoolRuleValidator defaultPendingPoolRuleValidator() {
        return new PendingPoolRuleValidator(
                new ArrayList<>(List.of(
                        new PendingPoolRuleWindowDaysRangeRule(120, 120),
                        new PendingPoolRuleRequiredNameRule("pending pool rule needs an entry"),
                        new PendingPoolRuleFxRateRangeRule(5.3, 3274.9),
                        new PendingPoolRuleSummaryLengthRule(120),
                        new PendingPoolRuleRevisionRangeRule(120, 3600))));
    }
}
