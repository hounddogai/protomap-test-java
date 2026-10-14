package com.acme.finance.fpna.scenario.claim;

public final class ScenarioClaims {
    private ScenarioClaims() {}

    /** Starts a scenario claim in status open. */
    public static ScenarioClaim newScenarioClaim(String code, String title) {
        return new ScenarioClaim(code, title, 0, false, 0.0, ScenarioClaimStatus.OPEN);
    }
}
