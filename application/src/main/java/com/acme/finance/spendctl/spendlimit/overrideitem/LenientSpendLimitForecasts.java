package com.acme.finance.spendctl.spendlimit.overrideitem;

public final class LenientSpendLimitForecasts {
    private LenientSpendLimitForecasts() {}

    /** Starts a lenient spend limit forecast in status draft. */
    public static LenientSpendLimitForecast newLenientSpendLimitForecast(String code, String label) {
        return new LenientSpendLimitForecast(code, label, "", "", "", 0, LenientSpendLimitForecastStatus.DRAFT);
    }
}
