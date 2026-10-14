package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioDraftRules {
    private ScenarioDraftRules() {}

    public static ScenarioDraftValidator defaultScenarioDraftValidator() {
        return new ScenarioDraftValidator(
                new ArrayList<>(List.of(
                        new ScenarioDraftVisibleGuardRule(32),
                        new ScenarioDraftAllowedCountryRule(new ArrayList<>(List.of("capped"))),
                        new ScenarioDraftSourceLengthRule(32))));
    }
}
