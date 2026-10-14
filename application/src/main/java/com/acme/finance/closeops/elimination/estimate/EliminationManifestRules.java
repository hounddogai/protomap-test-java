package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.List;

public final class EliminationManifestRules {
    private EliminationManifestRules() {}

    public static EliminationManifestValidator defaultEliminationManifestValidator() {
        return new EliminationManifestValidator(
                new ArrayList<>(List.of(
                        new EliminationManifestEndsAtRangeRule(16, 1000),
                        new EliminationManifestDurationMinutesRangeRule(120, 120),
                        new EliminationManifestRequiredLabelRule("elimination manifest needs a value"),
                        new EliminationManifestAttemptsRangeRule(120, 1000),
                        new EliminationManifestCodeLengthRule(32))));
    }
}
