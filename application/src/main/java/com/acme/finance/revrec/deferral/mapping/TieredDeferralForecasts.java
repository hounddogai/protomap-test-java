package com.acme.finance.revrec.deferral.mapping;

public final class TieredDeferralForecasts {
    private TieredDeferralForecasts() {}

    /** Starts a tiered deferral forecast in status proposed. */
    public static TieredDeferralForecast newTieredDeferralForecast(String code, String name) {
        return new TieredDeferralForecast(
                code,
                name,
                "",
                0,
                0,
                "",
                "",
                "",
                0,
                0,
                "",
                TieredDeferralForecastStatus.PROPOSED);
    }
}
