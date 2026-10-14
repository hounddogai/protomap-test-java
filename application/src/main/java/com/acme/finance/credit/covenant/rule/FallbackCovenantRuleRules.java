package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCovenantRuleRules {
    private FallbackCovenantRuleRules() {}

    public static FallbackCovenantRuleValidator defaultFallbackCovenantRuleValidator() {
        return new FallbackCovenantRuleValidator(
                new ArrayList<>(List.of(
                        new FallbackCovenantRuleRequiredTitleRule("fallback covenant rule needs this field"),
                        new FallbackCovenantRuleCostRangeRule(9.9, 2887.9),
                        new FallbackCovenantRuleRequiredRegionRule("fallback covenant rule needs a value"),
                        new FallbackCovenantRuleExpiresAtRangeRule(32, 1000))));
    }
}
