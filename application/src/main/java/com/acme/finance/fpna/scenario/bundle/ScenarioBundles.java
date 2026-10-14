package com.acme.finance.fpna.scenario.bundle;

public final class ScenarioBundles {
    private ScenarioBundles() {}

    /** Starts a scenario bundle in status requested. */
    public static ScenarioBundle newScenarioBundle(String code, String name) {
        return new ScenarioBundle(code, name, 0, 0.0, "", ScenarioBundleStatus.REQUESTED);
    }
}
