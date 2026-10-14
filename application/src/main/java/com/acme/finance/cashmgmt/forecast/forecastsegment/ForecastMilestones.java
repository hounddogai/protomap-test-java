package com.acme.finance.cashmgmt.forecast.forecastsegment;

public final class ForecastMilestones {
    private ForecastMilestones() {}

    /** Starts a forecast milestone in status proposed. */
    public static ForecastMilestone newForecastMilestone(String code, String title) {
        return new ForecastMilestone(code, title, "", 0.0, 0.0, 0.0, "", ForecastMilestoneStatus.PROPOSED);
    }
}
