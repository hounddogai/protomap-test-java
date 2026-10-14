package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public final class EliminationEstimateRules {
    private EliminationEstimateRules() {}

    public static EliminationEstimateValidator defaultEliminationEstimateValidator() {
        return new EliminationEstimateValidator(
                new ArrayList<>(List.of(
                        new EliminationEstimateCodePrefixRule("OPS"),
                        new EliminationEstimateNameLengthRule(80),
                        new EliminationEstimateAllowedNameRule(new ArrayList<>(List.of("lenient", "lenient", "pending"))))));
    }
}
