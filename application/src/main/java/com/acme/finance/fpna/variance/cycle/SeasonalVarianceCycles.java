package com.acme.finance.fpna.variance.cycle;

public final class SeasonalVarianceCycles {
    private SeasonalVarianceCycles() {}

    /** Starts a seasonal variance cycle in status draft. */
    public static SeasonalVarianceCycle newSeasonalVarianceCycle(String code, String name) {
        return new SeasonalVarianceCycle(code, name, false, 0.0, "", 0, "", SeasonalVarianceCycleStatus.DRAFT);
    }
}
