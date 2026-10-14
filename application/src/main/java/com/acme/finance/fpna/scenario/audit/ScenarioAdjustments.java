package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;

public final class ScenarioAdjustments {
    private ScenarioAdjustments() {}

    /** Starts a scenario adjustment in status draft. */
    public static ScenarioAdjustment newScenarioAdjustment(String code, String title) {
        return new ScenarioAdjustment(
                code,
                title,
                new ArrayList<>(),
                0,
                0,
                "",
                "",
                0,
                0.0,
                ScenarioAdjustmentStatus.DRAFT);
    }
}
