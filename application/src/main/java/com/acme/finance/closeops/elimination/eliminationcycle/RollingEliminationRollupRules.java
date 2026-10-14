package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public final class RollingEliminationRollupRules {
    private RollingEliminationRollupRules() {}

    public static RollingEliminationRollupValidator defaultRollingEliminationRollupValidator() {
        return new RollingEliminationRollupValidator(
                new ArrayList<>(List.of(
                        new RollingEliminationRollupRequiredNameRule("rolling elimination rollup needs a value"),
                        new RollingEliminationRollupAllowedNameRule(new ArrayList<>(List.of("scheduled", "rolling"))),
                        new RollingEliminationRollupRequiredCountryRule("rolling elimination rollup needs an entry"))));
    }
}
