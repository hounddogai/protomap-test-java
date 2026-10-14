package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingForecast item = RatingForecasts.newRatingForecast("code-535", "label-14");
        RatingForecastView view = RatingForecastViews.toRatingForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingForecastViews.toRatingForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
