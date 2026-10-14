package com.acme.finance.fpna.scenario.rollup;

public final class SeasonalScenarioRollups {
    private SeasonalScenarioRollups() {}

    /** Starts a seasonal scenario rollup in status new. */
    public static SeasonalScenarioRollup newSeasonalScenarioRollup(String code, String name) {
        return new SeasonalScenarioRollup(code, name, 0, "", "", "", 0, "", SeasonalScenarioRollupStatus.NEW);
    }
}
