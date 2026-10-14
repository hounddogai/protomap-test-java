package com.acme.finance.taxops.filing.filingforecast;

public final class PendingFilingForecasts {
    private PendingFilingForecasts() {}

    /** Starts a pending filing forecast in status planned. */
    public static PendingFilingForecast newPendingFilingForecast(String code, String name) {
        return new PendingFilingForecast(code, name, 0.0, "", 0, "", 0, PendingFilingForecastStatus.PLANNED);
    }
}
