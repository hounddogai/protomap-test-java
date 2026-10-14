package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalTaxLotForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalTaxLotForecast item = SeasonalTaxLotForecasts.newSeasonalTaxLotForecast("code-447", "title-301");
        SeasonalTaxLotForecastView view = SeasonalTaxLotForecastViews.toSeasonalTaxLotForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalTaxLotForecastViews.toSeasonalTaxLotForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
