package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public final class EliminationTierRules {
    private EliminationTierRules() {}

    public static EliminationTierValidator defaultEliminationTierValidator() {
        return new EliminationTierValidator(
                new ArrayList<>(List.of(
                        new EliminationTierRequiredUnitRule("elimination tier needs this field"),
                        new EliminationTierRequiredCodeRule("elimination tier needs this field"),
                        new EliminationTierMaximumRangeRule(4.8, 3573.7),
                        new EliminationTierCodeLengthRule(32),
                        new EliminationTierRequiredNameRule("elimination tier needs a value"))));
    }
}
