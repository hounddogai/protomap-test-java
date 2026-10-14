package com.acme.finance.cashmgmt.sweep.cycle;

public final class SeasonalSweepGroups {
    private SeasonalSweepGroups() {}

    /** Starts a seasonal sweep group in status draft. */
    public static SeasonalSweepGroup newSeasonalSweepGroup(String code, String name) {
        return new SeasonalSweepGroup(code, name, 0, 0, 0, 0, SeasonalSweepGroupStatus.DRAFT);
    }
}
