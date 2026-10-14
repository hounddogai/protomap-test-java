package com.acme.finance.fpna.scenario.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioBundleRules {
    private ScenarioBundleRules() {}

    public static ScenarioBundleValidator defaultScenarioBundleValidator() {
        return new ScenarioBundleValidator(
                new ArrayList<>(List.of(
                        new ScenarioBundleRequiredCodeRule("scenario bundle needs this field"),
                        new ScenarioBundleSummaryLengthRule(80),
                        new ScenarioBundleDurationMinutesRangeRule(3600, 86400),
                        new ScenarioBundleAllowedCodeRule(new ArrayList<>()),
                        new ScenarioBundleCodeLengthRule(86400))));
    }
}
