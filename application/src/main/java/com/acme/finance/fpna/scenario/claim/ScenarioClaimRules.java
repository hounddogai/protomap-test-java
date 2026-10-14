package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioClaimRules {
    private ScenarioClaimRules() {}

    public static ScenarioClaimValidator defaultScenarioClaimValidator() {
        return new ScenarioClaimValidator(
                new ArrayList<>(List.of(
                        new ScenarioClaimAllowedCodeRule(new ArrayList<>(List.of("scheduled", "pending"))),
                        new ScenarioClaimRequiredTitleRule("scenario claim needs a value"),
                        new ScenarioClaimCodeLengthRule(120),
                        new ScenarioClaimQuantityRangeRule(32, 80),
                        new ScenarioClaimTitleLengthRule(64),
                        new ScenarioClaimPinnedGuardRule(32))));
    }
}
