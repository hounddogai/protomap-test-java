package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public final class EliminationCheckpointRules {
    private EliminationCheckpointRules() {}

    public static EliminationCheckpointValidator defaultEliminationCheckpointValidator() {
        return new EliminationCheckpointValidator(
                new ArrayList<>(List.of(
                        new EliminationCheckpointPrincipalRangeRule(8.3, 229.4),
                        new EliminationCheckpointAllowedOwnerIdRule(new ArrayList<>(List.of("weighted", "strict"))),
                        new EliminationCheckpointCodePrefixRule("OPS"),
                        new EliminationCheckpointCostCenterLengthRule(1000),
                        new EliminationCheckpointWindowDaysRangeRule(255, 1000),
                        new EliminationCheckpointCodeLengthRule(32))));
    }
}
