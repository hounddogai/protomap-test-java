package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CovenantScoreRules {
    private CovenantScoreRules() {}

    public static CovenantScoreValidator defaultCovenantScoreValidator() {
        return new CovenantScoreValidator(
                new ArrayList<>(List.of(
                        new CovenantScoreEndsAtRangeRule(80, 255),
                        new CovenantScoreAllowedNameRule(new ArrayList<>()),
                        new CovenantScoreCodePrefixRule("REF"))));
    }
}
