package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public final class StrictEliminationExceptionRules {
    private StrictEliminationExceptionRules() {}

    public static StrictEliminationExceptionValidator defaultStrictEliminationExceptionValidator() {
        return new StrictEliminationExceptionValidator(
                new ArrayList<>(List.of(
                        new StrictEliminationExceptionRequiredRegionRule("strict elimination exception needs a value"),
                        new StrictEliminationExceptionAllowedChecksumRule(
                                new ArrayList<>(List.of("manual", "primary", "regional"))),
                        new StrictEliminationExceptionRequiredCodeRule("strict elimination exception needs this field"))));
    }
}
