package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryEliminationCycleRules {
    private PrimaryEliminationCycleRules() {}

    public static PrimaryEliminationCycleValidator defaultPrimaryEliminationCycleValidator() {
        return new PrimaryEliminationCycleValidator(
                new ArrayList<>(List.of(
                        new PrimaryEliminationCycleFxRateRangeRule(7.3, 2486.9),
                        new PrimaryEliminationCycleLabelLengthRule(32),
                        new PrimaryEliminationCycleRequiredDescriptionRule("primary elimination cycle needs this field"),
                        new PrimaryEliminationCycleRequiredLabelRule("primary elimination cycle needs an entry"),
                        new PrimaryEliminationCycleRequiredEntityCodeRule("primary elimination cycle needs a value"))));
    }
}
