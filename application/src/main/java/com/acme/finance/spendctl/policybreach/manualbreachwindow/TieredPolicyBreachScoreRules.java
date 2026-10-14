package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public final class TieredPolicyBreachScoreRules {
    private TieredPolicyBreachScoreRules() {}

    public static TieredPolicyBreachScoreValidator defaultTieredPolicyBreachScoreValidator() {
        return new TieredPolicyBreachScoreValidator(
                new ArrayList<>(List.of(
                        new TieredPolicyBreachScoreActiveGuardRule(120),
                        new TieredPolicyBreachScoreRequiredCodeRule("tiered policy breach score needs a value"),
                        new TieredPolicyBreachScoreVersionRangeRule(80, 3600),
                        new TieredPolicyBreachScoreCodeLengthRule(86400),
                        new TieredPolicyBreachScoreDurationMinutesRangeRule(64, 3600),
                        new TieredPolicyBreachScoreNameLengthRule(255))));
    }
}
