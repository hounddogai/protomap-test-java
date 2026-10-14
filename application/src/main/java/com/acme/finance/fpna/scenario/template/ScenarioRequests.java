package com.acme.finance.fpna.scenario.template;

import java.util.HashMap;

public final class ScenarioRequests {
    private ScenarioRequests() {}

    /** Starts a scenario request in status idle. */
    public static ScenarioRequest newScenarioRequest(String code, String title) {
        return new ScenarioRequest(
                code,
                title,
                new HashMap<>(),
                "",
                0,
                "",
                "",
                "",
                0.0,
                "",
                ScenarioRequestStatus.IDLE);
    }
}
