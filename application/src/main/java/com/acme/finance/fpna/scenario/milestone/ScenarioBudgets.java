package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;

public final class ScenarioBudgets {
    private ScenarioBudgets() {}

    /** Starts a scenario budget in status open. */
    public static ScenarioBudget newScenarioBudget(String code, String label) {
        return new ScenarioBudget(
                code,
                label,
                "",
                0.0,
                "",
                "",
                0.0,
                0.0,
                new ArrayList<>(),
                "",
                ScenarioBudgetStatus.OPEN);
    }
}
