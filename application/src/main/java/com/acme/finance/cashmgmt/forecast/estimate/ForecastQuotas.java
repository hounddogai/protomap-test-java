package com.acme.finance.cashmgmt.forecast.estimate;

public final class ForecastQuotas {
    private ForecastQuotas() {}

    /** Starts a forecast quota in status open. */
    public static ForecastQuota newForecastQuota(String code, String title) {
        return new ForecastQuota(code, title, "", 0.0, false, false, "", 0.0, ForecastQuotaStatus.OPEN);
    }
}
