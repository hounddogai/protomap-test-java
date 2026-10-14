package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("code-236", "title-253");
        StrictStatutoryReturnForecastView view = StrictStatutoryReturnForecastViews.toStrictStatutoryReturnForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictStatutoryReturnForecastViews.toStrictStatutoryReturnForecastViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
