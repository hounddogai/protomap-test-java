package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public final class EliminationAssignmentRules {
    private EliminationAssignmentRules() {}

    public static EliminationAssignmentValidator defaultEliminationAssignmentValidator() {
        return new EliminationAssignmentValidator(
                new ArrayList<>(List.of(
                        new EliminationAssignmentRequiredTitleRule("elimination assignment needs an entry"),
                        new EliminationAssignmentCodeLengthRule(80),
                        new EliminationAssignmentLabelLengthRule(255),
                        new EliminationAssignmentRequiredCodeRule("elimination assignment needs a value"),
                        new EliminationAssignmentTitleLengthRule(64))));
    }
}
