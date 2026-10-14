package com.acme.finance.leasing.renewal.entry;

public final class RenewalForecasts {
    private RenewalForecasts() {}

    /** Starts a renewal forecast in status created. */
    public static RenewalForecast newRenewalForecast(String code, String label) {
        return new RenewalForecast(code, label, 0, "", "", 0.0, "", false, 0, "", RenewalForecastStatus.CREATED);
    }
}
