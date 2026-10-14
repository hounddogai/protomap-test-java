package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackVendorSpendForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("code-458", "name-329");
        FallbackVendorSpendForecastView view = FallbackVendorSpendForecastViews.toFallbackVendorSpendForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackVendorSpendForecastViews.toFallbackVendorSpendForecastViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
