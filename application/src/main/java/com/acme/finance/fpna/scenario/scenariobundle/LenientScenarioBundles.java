package com.acme.finance.fpna.scenario.scenariobundle;

public final class LenientScenarioBundles {
    private LenientScenarioBundles() {}

    /** Starts a lenient scenario bundle in status requested. */
    public static LenientScenarioBundle newLenientScenarioBundle(String code, String name) {
        return new LenientScenarioBundle(code, name, 0.0, false, "", 0, LenientScenarioBundleStatus.REQUESTED);
    }
}
