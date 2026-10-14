package com.acme.finance.closeops.reconciliation.adjustment;

public final class ReconciliationForecasts {
    private ReconciliationForecasts() {}

    /** Starts a reconciliation forecast in status planned. */
    public static ReconciliationForecast newReconciliationForecast(String code, String title) {
        return new ReconciliationForecast(
                code,
                title,
                0,
                0,
                false,
                "",
                "",
                0.0,
                0.0,
                "",
                ReconciliationForecastStatus.PLANNED);
    }
}
