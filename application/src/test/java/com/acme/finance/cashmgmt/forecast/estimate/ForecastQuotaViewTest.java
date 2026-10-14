package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastQuota item = ForecastQuotas.newForecastQuota("code-50", "title-43");
        ForecastQuotaView view = ForecastQuotaViews.toForecastQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastQuotaViews.toForecastQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
