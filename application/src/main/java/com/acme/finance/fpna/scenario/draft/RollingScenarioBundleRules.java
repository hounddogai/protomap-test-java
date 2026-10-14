package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public final class RollingScenarioBundleRules {
    private RollingScenarioBundleRules() {}

    public static RollingScenarioBundleValidator defaultRollingScenarioBundleValidator() {
        return new RollingScenarioBundleValidator(
                new ArrayList<>(List.of(
                        new RollingScenarioBundleRetriesRangeRule(80, 3600),
                        new RollingScenarioBundleTitleLengthRule(255),
                        new RollingScenarioBundleCodePrefixRule("X"))));
    }
}
