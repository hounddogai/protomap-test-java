package com.acme.finance.closeops.elimination.notice;

public final class EliminationForecasts {
    private EliminationForecasts() {}

    /** Starts a elimination forecast in status new. */
    public static EliminationForecast newEliminationForecast(String code, String name) {
        return new EliminationForecast(code, name, "", 0, 0, "", "", false, "", 0, 0, EliminationForecastStatus.NEW);
    }
}
