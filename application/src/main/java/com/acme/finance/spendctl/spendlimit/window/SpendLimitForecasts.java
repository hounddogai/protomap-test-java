package com.acme.finance.spendctl.spendlimit.window;

public final class SpendLimitForecasts {
    private SpendLimitForecasts() {}

    /** Starts a spend limit forecast in status planned. */
    public static SpendLimitForecast newSpendLimitForecast(String code, String label) {
        return new SpendLimitForecast(code, label, 0, 0, 0, 0, 0.0, "", SpendLimitForecastStatus.PLANNED);
    }
}
