package com.acme.finance.taxops.taxreturn.returnpolicy;

public final class WeightedTaxReturnForecasts {
    private WeightedTaxReturnForecasts() {}

    /** Starts a weighted tax return forecast in status created. */
    public static WeightedTaxReturnForecast newWeightedTaxReturnForecast(String code, String label) {
        return new WeightedTaxReturnForecast(
                code,
                label,
                0.0,
                0.0,
                "",
                0.0,
                "",
                false,
                WeightedTaxReturnForecastStatus.CREATED);
    }
}
