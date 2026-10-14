package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioRecordRules {
    private ScenarioRecordRules() {}

    public static ScenarioRecordValidator defaultScenarioRecordValidator() {
        return new ScenarioRecordValidator(
                new ArrayList<>(List.of(
                        new ScenarioRecordRequiredCodeRule("scenario record needs an entry"),
                        new ScenarioRecordApprovedGuardRule(8.4),
                        new ScenarioRecordAllowedCodeRule(new ArrayList<>(List.of("fallback", "primary"))))));
    }
}
