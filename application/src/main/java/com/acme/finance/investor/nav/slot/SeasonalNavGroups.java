package com.acme.finance.investor.nav.slot;

public final class SeasonalNavGroups {
    private SeasonalNavGroups() {}

    /** Starts a seasonal nav group in status idle. */
    public static SeasonalNavGroup newSeasonalNavGroup(String code, String title) {
        return new SeasonalNavGroup(code, title, 0, 0, 0, 0.0, "", 0.0, "", "", SeasonalNavGroupStatus.IDLE);
    }
}
