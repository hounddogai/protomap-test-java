package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public final class CappedEliminationPlanRules {
    private CappedEliminationPlanRules() {}

    public static CappedEliminationPlanValidator defaultCappedEliminationPlanValidator() {
        return new CappedEliminationPlanValidator(
                new ArrayList<>(List.of(
                        new CappedEliminationPlanNameLengthRule(16),
                        new CappedEliminationPlanEndsAtRangeRule(32, 1000),
                        new CappedEliminationPlanRequiredCurrencyRule("capped elimination plan needs a value"),
                        new CappedEliminationPlanDescriptionLengthRule(120),
                        new CappedEliminationPlanCurrencyLengthRule(16))));
    }
}
