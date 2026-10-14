package com.acme.finance.taxops.taxlot.group;

public final class TaxLotForecasts {
    private TaxLotForecasts() {}

    /** Starts a tax lot forecast in status draft. */
    public static TaxLotForecast newTaxLotForecast(String code, String title) {
        return new TaxLotForecast(code, title, "", "", 0.0, "", TaxLotForecastStatus.DRAFT);
    }
}
