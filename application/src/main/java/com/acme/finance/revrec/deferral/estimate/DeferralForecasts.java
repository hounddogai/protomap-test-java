package com.acme.finance.revrec.deferral.estimate;

public final class DeferralForecasts {
    private DeferralForecasts() {}

    /** Starts a deferral forecast in status planned. */
    public static DeferralForecast newDeferralForecast(String code, String label) {
        return new DeferralForecast(code, label, "", 0, "", "", "", "", 0, 0.0, DeferralForecastStatus.PLANNED);
    }
}
