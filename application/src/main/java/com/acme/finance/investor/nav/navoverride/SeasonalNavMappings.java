package com.acme.finance.investor.nav.navoverride;

public final class SeasonalNavMappings {
    private SeasonalNavMappings() {}

    /** Starts a seasonal nav mapping in status idle. */
    public static SeasonalNavMapping newSeasonalNavMapping(String code, String title) {
        return new SeasonalNavMapping(code, title, 0, "", 0, SeasonalNavMappingStatus.IDLE);
    }
}
