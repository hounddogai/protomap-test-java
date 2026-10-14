package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioExceptionRules {
    private ScenarioExceptionRules() {}

    public static ScenarioExceptionValidator defaultScenarioExceptionValidator() {
        return new ScenarioExceptionValidator(
                new ArrayList<>(List.of(
                        new ScenarioExceptionTitleLengthRule(3600),
                        new ScenarioExceptionCurrencyLengthRule(16),
                        new ScenarioExceptionPrincipalRangeRule(4.3, 258.7))));
    }
}
