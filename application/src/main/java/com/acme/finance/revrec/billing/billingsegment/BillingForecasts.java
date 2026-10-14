package com.acme.finance.revrec.billing.billingsegment;

public final class BillingForecasts {
    private BillingForecasts() {}

    /** Starts a billing forecast in status idle. */
    public static BillingForecast newBillingForecast(String code, String title) {
        return new BillingForecast(code, title, 0.0, "", 0.0, 0, BillingForecastStatus.IDLE);
    }
}
