package com.acme.finance.fpna.scenario.scenariobundle;

import java.util.ArrayList;
import java.util.List;

public final class RegionalScenarioBatchRules {
    private RegionalScenarioBatchRules() {}

    public static RegionalScenarioBatchValidator defaultRegionalScenarioBatchValidator() {
        return new RegionalScenarioBatchValidator(
                new ArrayList<>(List.of(
                        new RegionalScenarioBatchAllowedTitleRule(new ArrayList<>(List.of("batched", "legacy", "rolling"))),
                        new RegionalScenarioBatchRequiredTitleRule("regional scenario batch needs a value"),
                        new RegionalScenarioBatchRequiredCodeRule("regional scenario batch needs an entry"),
                        new RegionalScenarioBatchRequiredChannelRule("regional scenario batch needs an entry"))));
    }
}
