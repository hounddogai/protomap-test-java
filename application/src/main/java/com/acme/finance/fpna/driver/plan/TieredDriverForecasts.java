package com.acme.finance.fpna.driver.plan;

public final class TieredDriverForecasts {
    private TieredDriverForecasts() {}

    /** Starts a tiered driver forecast in status draft. */
    public static TieredDriverForecast newTieredDriverForecast(String code, String name) {
        return new TieredDriverForecast(code, name, 0.0, "", 0.0, "", TieredDriverForecastStatus.DRAFT);
    }
}
