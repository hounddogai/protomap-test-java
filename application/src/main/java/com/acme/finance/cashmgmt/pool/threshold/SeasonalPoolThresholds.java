package com.acme.finance.cashmgmt.pool.threshold;

public final class SeasonalPoolThresholds {
    private SeasonalPoolThresholds() {}

    /** Starts a seasonal pool threshold in status planned. */
    public static SeasonalPoolThreshold newSeasonalPoolThreshold(String code, String name) {
        return new SeasonalPoolThreshold(code, name, 0, 0.0, "", false, "", 0, SeasonalPoolThresholdStatus.PLANNED);
    }
}
