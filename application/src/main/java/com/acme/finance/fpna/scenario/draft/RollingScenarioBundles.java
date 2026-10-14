package com.acme.finance.fpna.scenario.draft;

public final class RollingScenarioBundles {
    private RollingScenarioBundles() {}

    /** Starts a rolling scenario bundle in status proposed. */
    public static RollingScenarioBundle newRollingScenarioBundle(String code, String title) {
        return new RollingScenarioBundle(code, title, 0, "", "", 0, 0.0, RollingScenarioBundleStatus.PROPOSED);
    }
}
