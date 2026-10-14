package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("code-172", "title-774");
        TaxLotForecastView view = TaxLotForecastViews.toTaxLotForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotForecastViews.toTaxLotForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
