package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public final class EliminationThresholdRules {
    private EliminationThresholdRules() {}

    public static EliminationThresholdValidator defaultEliminationThresholdValidator() {
        return new EliminationThresholdValidator(
                new ArrayList<>(List.of(
                        new EliminationThresholdQuantityRangeRule(1000, 1000),
                        new EliminationThresholdWeightRangeRule(7.2, 4552.8),
                        new EliminationThresholdRequiredNameRule("elimination threshold needs a value"),
                        new EliminationThresholdPhoneLengthRule(64))));
    }
}
