package com.acme.finance.taxops.provision.window;

public final class FallbackProvisionForecasts {
    private FallbackProvisionForecasts() {}

    /** Starts a fallback provision forecast in status planned. */
    public static FallbackProvisionForecast newFallbackProvisionForecast(String code, String name) {
        return new FallbackProvisionForecast(code, name, 0.0, "", false, 0.0, FallbackProvisionForecastStatus.PLANNED);
    }
}
