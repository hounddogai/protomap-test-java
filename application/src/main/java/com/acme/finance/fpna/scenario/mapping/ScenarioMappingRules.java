package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioMappingRules {
    private ScenarioMappingRules() {}

    public static ScenarioMappingValidator defaultScenarioMappingValidator() {
        return new ScenarioMappingValidator(
                new ArrayList<>(List.of(
                        new ScenarioMappingCounterpartyLengthRule(80),
                        new ScenarioMappingRetriesRangeRule(80, 120),
                        new ScenarioMappingCodePrefixRule("ACM"),
                        new ScenarioMappingAllowedCounterpartyRule(new ArrayList<>()))));
    }
}
