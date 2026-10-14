package com.acme.finance.credit.rating.request;

import java.util.ArrayList;

public final class RatingForecasts {
    private RatingForecasts() {}

    /** Starts a rating forecast in status requested. */
    public static RatingForecast newRatingForecast(String code, String label) {
        return new RatingForecast(
                code,
                label,
                0,
                "",
                "",
                0,
                "",
                false,
                "",
                new ArrayList<>(),
                RatingForecastStatus.REQUESTED);
    }
}
