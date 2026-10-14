package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioTargetRules {
    private ScenarioTargetRules() {}

    public static ScenarioTargetValidator defaultScenarioTargetValidator() {
        return new ScenarioTargetValidator(
                new ArrayList<>(List.of(
                        new ScenarioTargetArchivedGuardRule(16),
                        new ScenarioTargetRequiredLabelRule("scenario target needs an entry"),
                        new ScenarioTargetRequiredLedgerCodeRule("scenario target needs a value"),
                        new ScenarioTargetRatioRangeRule(8.1, 2205.1))));
    }
}
