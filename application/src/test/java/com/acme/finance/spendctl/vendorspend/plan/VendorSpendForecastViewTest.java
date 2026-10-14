package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendForecast item = VendorSpendForecasts.newVendorSpendForecast("code-339", "title-8");
        VendorSpendForecastView view = VendorSpendForecastViews.toVendorSpendForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendForecastViews.toVendorSpendForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
