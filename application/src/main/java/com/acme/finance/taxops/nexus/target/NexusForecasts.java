package com.acme.finance.taxops.nexus.target;

public final class NexusForecasts {
    private NexusForecasts() {}

    /** Starts a nexus forecast in status new. */
    public static NexusForecast newNexusForecast(String code, String name) {
        return new NexusForecast(code, name, 0, "", "", 0, 0.0, NexusForecastStatus.NEW);
    }
}
