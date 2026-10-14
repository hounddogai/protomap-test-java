package com.acme.finance.cashmgmt.sweep.notice;

public final class SeasonalSweepThresholds {
    private SeasonalSweepThresholds() {}

    /** Starts a seasonal sweep threshold in status idle. */
    public static SeasonalSweepThreshold newSeasonalSweepThreshold(String code, String title) {
        return new SeasonalSweepThreshold(code, title, "", 0, "", 0, "", 0.0, "", SeasonalSweepThresholdStatus.IDLE);
    }
}
