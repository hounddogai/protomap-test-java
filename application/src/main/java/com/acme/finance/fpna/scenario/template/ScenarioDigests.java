package com.acme.finance.fpna.scenario.template;

public final class ScenarioDigests {
    private ScenarioDigests() {}

    /** Starts a scenario digest in status created. */
    public static ScenarioDigest newScenarioDigest(String code, String name) {
        return new ScenarioDigest(code, name, "", 0.0, false, "", "", "", "", ScenarioDigestStatus.CREATED);
    }
}
