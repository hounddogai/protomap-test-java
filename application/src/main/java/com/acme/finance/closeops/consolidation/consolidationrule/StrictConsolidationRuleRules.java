package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public final class StrictConsolidationRuleRules {
    private StrictConsolidationRuleRules() {}

    public static StrictConsolidationRuleValidator defaultStrictConsolidationRuleValidator() {
        return new StrictConsolidationRuleValidator(
                new ArrayList<>(List.of(
                        new StrictConsolidationRuleRequiredTitleRule("strict consolidation rule needs this field"),
                        new StrictConsolidationRuleArchivedGuardRule(120),
                        new StrictConsolidationRuleAttemptsRangeRule(80, 1000))));
    }
}
