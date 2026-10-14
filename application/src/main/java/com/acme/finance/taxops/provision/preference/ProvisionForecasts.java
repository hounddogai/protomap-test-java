package com.acme.finance.taxops.provision.preference;

public final class ProvisionForecasts {
    private ProvisionForecasts() {}

    /** Starts a provision forecast in status requested. */
    public static ProvisionForecast newProvisionForecast(String code, String title) {
        return new ProvisionForecast(
                code,
                title,
                "",
                "",
                0.0,
                0.0,
                0,
                false,
                0.0,
                0.0,
                ProvisionForecastStatus.REQUESTED);
    }
}
