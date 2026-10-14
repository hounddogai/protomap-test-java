package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public final class RollingCovenantBaselineRules {
    private RollingCovenantBaselineRules() {}

    public static RollingCovenantBaselineValidator defaultRollingCovenantBaselineValidator() {
        return new RollingCovenantBaselineValidator(
                new ArrayList<>(List.of(
                        new RollingCovenantBaselineTitleLengthRule(32),
                        new RollingCovenantBaselineRequiredNotesRule("rolling covenant baseline needs a value"),
                        new RollingCovenantBaselineRequiredCodeRule("rolling covenant baseline needs an entry"),
                        new RollingCovenantBaselineNotesLengthRule(16),
                        new RollingCovenantBaselineCodePrefixRule("X"))));
    }
}
