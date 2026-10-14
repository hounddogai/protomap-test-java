package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioGroupRules {
    private ScenarioGroupRules() {}

    public static ScenarioGroupValidator defaultScenarioGroupValidator() {
        return new ScenarioGroupValidator(
                new ArrayList<>(List.of(
                        new ScenarioGroupRequiredLabelRule("scenario group needs a value"),
                        new ScenarioGroupRequiredContactEmailRule("scenario group needs this field"),
                        new ScenarioGroupCodePrefixRule("OPS"),
                        new ScenarioGroupAllowedCodeRule(new ArrayList<>(List.of("tiered"))),
                        new ScenarioGroupThresholdRangeRule(1.4, 4199.4))));
    }
}
