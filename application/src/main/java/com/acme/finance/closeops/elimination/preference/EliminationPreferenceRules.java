package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public final class EliminationPreferenceRules {
    private EliminationPreferenceRules() {}

    public static EliminationPreferenceValidator defaultEliminationPreferenceValidator() {
        return new EliminationPreferenceValidator(
                new ArrayList<>(List.of(
                        new EliminationPreferenceBudgetRangeRule(8.1, 2031.4),
                        new EliminationPreferenceAllowedCodeRule(new ArrayList<>(List.of("capped", "lenient", "batched"))),
                        new EliminationPreferenceRequiredNotesRule("elimination preference needs this field"))));
    }
}
