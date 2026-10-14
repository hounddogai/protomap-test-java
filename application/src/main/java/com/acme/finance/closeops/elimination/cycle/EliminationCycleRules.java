package com.acme.finance.closeops.elimination.cycle;

import java.util.ArrayList;
import java.util.List;

public final class EliminationCycleRules {
    private EliminationCycleRules() {}

    public static EliminationCycleValidator defaultEliminationCycleValidator() {
        return new EliminationCycleValidator(
                new ArrayList<>(List.of(
                        new EliminationCycleLabelLengthRule(16),
                        new EliminationCycleRequiredExternalRefRule("elimination cycle needs this field"),
                        new EliminationCycleAllowedLabelRule(new ArrayList<>(List.of("adaptive"))))));
    }
}
