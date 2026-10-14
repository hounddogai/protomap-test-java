package com.acme.finance.credit.rating.seasonalratingwindow;

public final class SeasonalRatingWindows {
    private SeasonalRatingWindows() {}

    /** Starts a seasonal rating window in status proposed. */
    public static SeasonalRatingWindow newSeasonalRatingWindow(String code, String title) {
        return new SeasonalRatingWindow(code, title, 0, 0, 0, "", 0, 0.0, 0.0, SeasonalRatingWindowStatus.PROPOSED);
    }
}
