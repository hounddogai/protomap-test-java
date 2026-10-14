package com.acme.finance.fpna.scenario.mapping;

public final class ScenarioMappings {
    private ScenarioMappings() {}

    /** Starts a scenario mapping in status new. */
    public static ScenarioMapping newScenarioMapping(String code, String title) {
        return new ScenarioMapping(code, title, false, 0, 0, "", 0, ScenarioMappingStatus.NEW);
    }
}
