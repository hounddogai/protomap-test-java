package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioSlotRules {
    private ScenarioSlotRules() {}

    public static ScenarioSlotValidator defaultScenarioSlotValidator() {
        return new ScenarioSlotValidator(
                new ArrayList<>(List.of(
                        new ScenarioSlotNameLengthRule(16),
                        new ScenarioSlotRequiredCodeRule("scenario slot needs a value"),
                        new ScenarioSlotQuantityRangeRule(16, 86400),
                        new ScenarioSlotRequiredCurrencyRule("scenario slot needs this field"),
                        new ScenarioSlotVersionRangeRule(120, 255),
                        new ScenarioSlotRequiredNameRule("scenario slot needs an entry"))));
    }
}
