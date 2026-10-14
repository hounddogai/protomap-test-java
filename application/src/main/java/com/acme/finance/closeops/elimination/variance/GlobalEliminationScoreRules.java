package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public final class GlobalEliminationScoreRules {
    private GlobalEliminationScoreRules() {}

    public static GlobalEliminationScoreValidator defaultGlobalEliminationScoreValidator() {
        return new GlobalEliminationScoreValidator(
                new ArrayList<>(List.of(
                        new GlobalEliminationScoreCodePrefixRule("ACM"),
                        new GlobalEliminationScoreRateRangeRule(3.5, 2236.5),
                        new GlobalEliminationScoreRequiredNameRule("global elimination score needs this field"),
                        new GlobalEliminationScoreCodeLengthRule(16),
                        new GlobalEliminationScoreAllowedNameRule(new ArrayList<>()),
                        new GlobalEliminationScoreNameLengthRule(1000))));
    }
}
