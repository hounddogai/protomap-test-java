package com.acme.finance.cashmgmt.forecast.template;

public final class ScheduledForecastGroups {
    private ScheduledForecastGroups() {}

    /** Starts a scheduled forecast group in status open. */
    public static ScheduledForecastGroup newScheduledForecastGroup(String code, String label) {
        return new ScheduledForecastGroup(code, label, "", 0.0, 0.0, 0, "", "", ScheduledForecastGroupStatus.OPEN);
    }
}
