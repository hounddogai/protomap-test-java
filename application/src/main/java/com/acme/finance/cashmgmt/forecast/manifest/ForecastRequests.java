package com.acme.finance.cashmgmt.forecast.manifest;

public final class ForecastRequests {
    private ForecastRequests() {}

    /** Starts a forecast request in status draft. */
    public static ForecastRequest newForecastRequest(String code, String name) {
        return new ForecastRequest(code, name, 0.0, 0.0, 0.0, "", "", ForecastRequestStatus.DRAFT);
    }
}
