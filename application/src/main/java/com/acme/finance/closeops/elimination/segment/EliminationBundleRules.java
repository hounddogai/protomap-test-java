package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public final class EliminationBundleRules {
    private EliminationBundleRules() {}

    public static EliminationBundleValidator defaultEliminationBundleValidator() {
        return new EliminationBundleValidator(
                new ArrayList<>(List.of(
                        new EliminationBundleRequiredCodeRule("elimination bundle needs this field"),
                        new EliminationBundleUnitLengthRule(16),
                        new EliminationBundleCodePrefixRule("X"),
                        new EliminationBundleApprovalLimitRangeRule(1.6, 1280.5),
                        new EliminationBundleAllowedCountryRule(new ArrayList<>(List.of("batched", "weighted", "weighted"))),
                        new EliminationBundleRequiredTitleRule("elimination bundle needs an entry"))));
    }
}
