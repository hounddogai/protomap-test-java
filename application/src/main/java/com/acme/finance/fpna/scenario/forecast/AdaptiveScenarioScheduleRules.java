package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveScenarioScheduleRules {
    private AdaptiveScenarioScheduleRules() {}

    public static AdaptiveScenarioScheduleValidator defaultAdaptiveScenarioScheduleValidator() {
        return new AdaptiveScenarioScheduleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveScenarioScheduleFxRateRangeRule(2.2, 3355.0),
                        new AdaptiveScenarioScheduleRequiredContactEmailRule("adaptive scenario schedule needs a value"),
                        new AdaptiveScenarioScheduleCodePrefixRule("Q"),
                        new AdaptiveScenarioScheduleCodeLengthRule(3600))));
    }
}
