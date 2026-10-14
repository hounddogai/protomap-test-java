package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioDigestRules {
    private ScenarioDigestRules() {}

    public static ScenarioDigestValidator defaultScenarioDigestValidator() {
        return new ScenarioDigestValidator(
                new ArrayList<>(List.of(
                        new ScenarioDigestRequiredChannelRule("scenario digest needs this field"),
                        new ScenarioDigestRequiredNameRule("scenario digest needs a value"),
                        new ScenarioDigestArchivedGuardRule(6.8))));
    }
}
