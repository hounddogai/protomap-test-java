package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioAdjustmentRules {
    private ScenarioAdjustmentRules() {}

    public static ScenarioAdjustmentValidator defaultScenarioAdjustmentValidator() {
        return new ScenarioAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ScenarioAdjustmentEndsAtRangeRule(64, 80),
                        new ScenarioAdjustmentCodePrefixRule("X"),
                        new ScenarioAdjustmentTitleLengthRule(32),
                        new ScenarioAdjustmentLabelLengthRule(120),
                        new ScenarioAdjustmentAllowedLabelRule(new ArrayList<>(List.of("capped", "manual"))))));
    }
}
