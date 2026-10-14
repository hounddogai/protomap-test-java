package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioOverrideRules {
    private ScenarioOverrideRules() {}

    public static ScenarioOverrideValidator defaultScenarioOverrideValidator() {
        return new ScenarioOverrideValidator(
                new ArrayList<>(List.of(
                        new ScenarioOverrideTaxRateRangeRule(5.6, 4436.5),
                        new ScenarioOverrideRequiredLabelRule("scenario override needs this field"),
                        new ScenarioOverrideCodeLengthRule(32),
                        new ScenarioOverrideRegionLengthRule(120),
                        new ScenarioOverrideCodePrefixRule("ACM"),
                        new ScenarioOverrideArchivedGuardRule(7.1))));
    }
}
