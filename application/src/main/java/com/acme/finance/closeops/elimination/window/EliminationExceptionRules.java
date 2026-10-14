package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public final class EliminationExceptionRules {
    private EliminationExceptionRules() {}

    public static EliminationExceptionValidator defaultEliminationExceptionValidator() {
        return new EliminationExceptionValidator(
                new ArrayList<>(List.of(
                        new EliminationExceptionNameLengthRule(64),
                        new EliminationExceptionCodePrefixRule("REF"),
                        new EliminationExceptionAllowedNameRule(new ArrayList<>(List.of("strict"))),
                        new EliminationExceptionRequiredLabelRule("elimination exception needs an entry"))));
    }
}
