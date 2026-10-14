package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public final class EliminationRollupRules {
    private EliminationRollupRules() {}

    public static EliminationRollupValidator defaultEliminationRollupValidator() {
        return new EliminationRollupValidator(
                new ArrayList<>(List.of(
                        new EliminationRollupNameLengthRule(255),
                        new EliminationRollupRequiredSourceRule("elimination rollup needs this field"),
                        new EliminationRollupRequiredGlAccountRule("elimination rollup needs this field"))));
    }
}
