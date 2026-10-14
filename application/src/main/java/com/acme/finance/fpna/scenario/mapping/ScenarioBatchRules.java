package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioBatchRules {
    private ScenarioBatchRules() {}

    public static ScenarioBatchValidator defaultScenarioBatchValidator() {
        return new ScenarioBatchValidator(
                new ArrayList<>(List.of(
                        new ScenarioBatchRequiredLabelRule("scenario batch needs a value"),
                        new ScenarioBatchMarginRangeRule(4.0, 1223.2),
                        new ScenarioBatchCapacityRangeRule(80, 255))));
    }
}
