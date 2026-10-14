package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyContractForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("code-704", "title-858");
        LegacyContractForecastView view = LegacyContractForecastViews.toLegacyContractForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyContractForecastViews.toLegacyContractForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
