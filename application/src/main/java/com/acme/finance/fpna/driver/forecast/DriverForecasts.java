package com.acme.finance.fpna.driver.forecast;

public final class DriverForecasts {
    private DriverForecasts() {}

    /** Starts a driver forecast in status proposed. */
    public static DriverForecast newDriverForecast(String code, String title) {
        return new DriverForecast(code, title, 0, 0.0, "", 0.0, "", DriverForecastStatus.PROPOSED);
    }
}
