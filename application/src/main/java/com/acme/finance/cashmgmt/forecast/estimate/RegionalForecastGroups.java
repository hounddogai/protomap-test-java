package com.acme.finance.cashmgmt.forecast.estimate;

public final class RegionalForecastGroups {
    private RegionalForecastGroups() {}

    /** Starts a regional forecast group in status planned. */
    public static RegionalForecastGroup newRegionalForecastGroup(String code, String title) {
        return new RegionalForecastGroup(code, title, 0, "", "", RegionalForecastGroupStatus.PLANNED);
    }
}
