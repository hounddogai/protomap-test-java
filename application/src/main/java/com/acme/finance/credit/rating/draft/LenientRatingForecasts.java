package com.acme.finance.credit.rating.draft;

public final class LenientRatingForecasts {
    private LenientRatingForecasts() {}

    /** Starts a lenient rating forecast in status proposed. */
    public static LenientRatingForecast newLenientRatingForecast(String code, String title) {
        return new LenientRatingForecast(code, title, 0, "", 0.0, LenientRatingForecastStatus.PROPOSED);
    }
}
