package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioRollupRules {
    private ScenarioRollupRules() {}

    public static ScenarioRollupValidator defaultScenarioRollupValidator() {
        return new ScenarioRollupValidator(
                new ArrayList<>(List.of(
                        new ScenarioRollupLabelLengthRule(86400),
                        new ScenarioRollupRequiredLabelRule("scenario rollup needs a value"),
                        new ScenarioRollupActiveGuardRule(2.1),
                        new ScenarioRollupCodePrefixRule("Q"),
                        new ScenarioRollupEndsAtRangeRule(16, 32))));
    }
}
