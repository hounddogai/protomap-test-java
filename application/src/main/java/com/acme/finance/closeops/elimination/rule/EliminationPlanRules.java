package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public final class EliminationPlanRules {
    private EliminationPlanRules() {}

    public static EliminationPlanValidator defaultEliminationPlanValidator() {
        return new EliminationPlanValidator(
                new ArrayList<>(List.of(
                        new EliminationPlanExpiresAtRangeRule(16, 80),
                        new EliminationPlanRequiredCodeRule("elimination plan needs an entry"),
                        new EliminationPlanVersionRangeRule(32, 3600),
                        new EliminationPlanCodeLengthRule(86400),
                        new EliminationPlanCodePrefixRule("REF"),
                        new EliminationPlanAllowedCodeRule(new ArrayList<>(List.of("global", "default", "fallback"))))));
    }
}
