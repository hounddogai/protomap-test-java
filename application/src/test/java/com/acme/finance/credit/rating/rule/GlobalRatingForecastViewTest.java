package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalRatingForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("code-752", "label-576");
        GlobalRatingForecastView view = GlobalRatingForecastViews.toGlobalRatingForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalRatingForecastViews.toGlobalRatingForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
