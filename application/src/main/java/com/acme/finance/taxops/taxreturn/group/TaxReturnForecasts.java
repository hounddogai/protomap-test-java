package com.acme.finance.taxops.taxreturn.group;

public final class TaxReturnForecasts {
    private TaxReturnForecasts() {}

    /** Starts a tax return forecast in status requested. */
    public static TaxReturnForecast newTaxReturnForecast(String code, String title) {
        return new TaxReturnForecast(
                code,
                title,
                "",
                false,
                0.0,
                0.0,
                0.0,
                0.0,
                0.0,
                0,
                "",
                TaxReturnForecastStatus.REQUESTED);
    }
}
