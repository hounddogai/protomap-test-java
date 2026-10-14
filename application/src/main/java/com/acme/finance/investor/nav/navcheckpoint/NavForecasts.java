package com.acme.finance.investor.nav.navcheckpoint;

import java.util.HashMap;

public final class NavForecasts {
    private NavForecasts() {}

    /** Starts a nav forecast in status planned. */
    public static NavForecast newNavForecast(String code, String label) {
        return new NavForecast(code, label, 0, "", new HashMap<>(), 0, "", 0, "", 0, NavForecastStatus.PLANNED);
    }
}
