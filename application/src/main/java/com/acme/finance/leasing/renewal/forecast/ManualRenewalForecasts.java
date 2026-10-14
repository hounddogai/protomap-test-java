package com.acme.finance.leasing.renewal.forecast;

public final class ManualRenewalForecasts {
    private ManualRenewalForecasts() {}

    /** Starts a manual renewal forecast in status requested. */
    public static ManualRenewalForecast newManualRenewalForecast(String code, String name) {
        return new ManualRenewalForecast(code, name, 0.0, 0, 0.0, ManualRenewalForecastStatus.REQUESTED);
    }
}
