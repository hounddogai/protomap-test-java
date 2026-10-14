package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public final class EliminationTargetRules {
    private EliminationTargetRules() {}

    public static EliminationTargetValidator defaultEliminationTargetValidator() {
        return new EliminationTargetValidator(
                new ArrayList<>(List.of(
                        new EliminationTargetPinnedGuardRule(32),
                        new EliminationTargetQuantityRangeRule(16, 3600),
                        new EliminationTargetExpiresAtRangeRule(80, 120))));
    }
}
