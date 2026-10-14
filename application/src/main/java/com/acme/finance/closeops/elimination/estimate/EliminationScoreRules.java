package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public final class EliminationScoreRules {
    private EliminationScoreRules() {}

    public static EliminationScoreValidator defaultEliminationScoreValidator() {
        return new EliminationScoreValidator(
                new ArrayList<>(List.of(
                        new EliminationScoreTitleLengthRule(86400),
                        new EliminationScoreTenorDaysRangeRule(80, 1000),
                        new EliminationScoreEntityCodeLengthRule(16),
                        new EliminationScoreCostCenterLengthRule(64),
                        new EliminationScoreAllowedCodeRule(new ArrayList<>(List.of("scheduled", "fallback", "legacy"))),
                        new EliminationScoreTaxRateRangeRule(0.4, 3443.5))));
    }
}
