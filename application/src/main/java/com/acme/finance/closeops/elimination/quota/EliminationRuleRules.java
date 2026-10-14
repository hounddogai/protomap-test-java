package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public final class EliminationRuleRules {
    private EliminationRuleRules() {}

    public static EliminationRuleValidator defaultEliminationRuleValidator() {
        return new EliminationRuleValidator(
                new ArrayList<>(List.of(
                        new EliminationRulePriorityRangeRule(1000, 86400),
                        new EliminationRuleRequiredSummaryRule("elimination rule needs an entry"),
                        new EliminationRulePinnedGuardRule(80),
                        new EliminationRuleDescriptionLengthRule(255),
                        new EliminationRuleCodeLengthRule(1000),
                        new EliminationRuleRequiredCodeRule("elimination rule needs an entry"))));
    }
}
