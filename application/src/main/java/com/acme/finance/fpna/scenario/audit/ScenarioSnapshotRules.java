package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioSnapshotRules {
    private ScenarioSnapshotRules() {}

    public static ScenarioSnapshotValidator defaultScenarioSnapshotValidator() {
        return new ScenarioSnapshotValidator(
                new ArrayList<>(List.of(
                        new ScenarioSnapshotRequiredDescriptionRule("scenario snapshot needs an entry"),
                        new ScenarioSnapshotLabelLengthRule(16),
                        new ScenarioSnapshotCurrencyLengthRule(3600))));
    }
}
