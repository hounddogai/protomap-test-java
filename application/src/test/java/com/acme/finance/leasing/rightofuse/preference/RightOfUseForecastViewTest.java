package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseForecast item = RightOfUseForecasts.newRightOfUseForecast("code-908", "name-354");
        RightOfUseForecastView view = RightOfUseForecastViews.toRightOfUseForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseForecastViews.toRightOfUseForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
