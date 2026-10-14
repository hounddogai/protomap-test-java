package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public final class EliminationRequestRules {
    private EliminationRequestRules() {}

    public static EliminationRequestValidator defaultEliminationRequestValidator() {
        return new EliminationRequestValidator(
                new ArrayList<>(List.of(
                        new EliminationRequestRequiredCodeRule("elimination request needs a value"),
                        new EliminationRequestCodeLengthRule(32),
                        new EliminationRequestActiveGuardRule(3600))));
    }
}
