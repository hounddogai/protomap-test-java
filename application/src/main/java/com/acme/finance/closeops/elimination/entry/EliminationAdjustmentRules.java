package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public final class EliminationAdjustmentRules {
    private EliminationAdjustmentRules() {}

    public static EliminationAdjustmentValidator defaultEliminationAdjustmentValidator() {
        return new EliminationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new EliminationAdjustmentLabelLengthRule(32),
                        new EliminationAdjustmentRequiredLabelRule("elimination adjustment needs a value"),
                        new EliminationAdjustmentCodeLengthRule(16),
                        new EliminationAdjustmentRequiredCodeRule("elimination adjustment needs an entry"),
                        new EliminationAdjustmentUpdatedAtRangeRule(64, 3600),
                        new EliminationAdjustmentMarginRangeRule(1.6, 4888.6))));
    }
}
