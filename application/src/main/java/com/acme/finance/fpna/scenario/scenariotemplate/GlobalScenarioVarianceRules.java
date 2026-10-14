package com.acme.finance.fpna.scenario.scenariotemplate;

import java.util.ArrayList;
import java.util.List;

public final class GlobalScenarioVarianceRules {
    private GlobalScenarioVarianceRules() {}

    public static GlobalScenarioVarianceValidator defaultGlobalScenarioVarianceValidator() {
        return new GlobalScenarioVarianceValidator(
                new ArrayList<>(List.of(
                        new GlobalScenarioVarianceRequiredLabelRule("global scenario variance needs a value"),
                        new GlobalScenarioVarianceRequiredCurrencyRule("global scenario variance needs this field"),
                        new GlobalScenarioVarianceAllowedCodeRule(new ArrayList<>(List.of("capped"))))));
    }
}
