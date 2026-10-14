package com.acme.finance.fpna.variance.forecast;

public final class VarianceForecasts {
    private VarianceForecasts() {}

    /** Starts a variance forecast in status new. */
    public static VarianceForecast newVarianceForecast(String code, String label) {
        return new VarianceForecast(code, label, 0.0, 0.0, false, "", 0.0, VarianceForecastStatus.NEW);
    }
}
