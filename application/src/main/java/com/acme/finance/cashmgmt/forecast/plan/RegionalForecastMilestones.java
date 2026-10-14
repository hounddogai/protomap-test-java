package com.acme.finance.cashmgmt.forecast.plan;

public final class RegionalForecastMilestones {
    private RegionalForecastMilestones() {}

    /** Starts a regional forecast milestone in status new. */
    public static RegionalForecastMilestone newRegionalForecastMilestone(String code, String label) {
        return new RegionalForecastMilestone(code, label, "", 0, 0.0, RegionalForecastMilestoneStatus.NEW);
    }
}
