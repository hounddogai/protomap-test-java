package com.acme.finance.fpna.scenario.scenariobundle;

public final class RegionalScenarioBatches {
    private RegionalScenarioBatches() {}

    /** Starts a regional scenario batch in status open. */
    public static RegionalScenarioBatch newRegionalScenarioBatch(String code, String title) {
        return new RegionalScenarioBatch(code, title, "", 0, 0, 0.0, 0, 0, RegionalScenarioBatchStatus.OPEN);
    }
}
