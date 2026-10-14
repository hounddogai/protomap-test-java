package com.acme.finance.revrec.deferral.schedule;

public final class ManualDeferralForecasts {
    private ManualDeferralForecasts() {}

    /** Starts a manual deferral forecast in status new. */
    public static ManualDeferralForecast newManualDeferralForecast(String code, String label) {
        return new ManualDeferralForecast(code, label, 0, false, 0.0, 0, "", 0.0, ManualDeferralForecastStatus.NEW);
    }
}
