package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualForecastDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("code-280", "name-247");
        ManualForecastDraftView view = ManualForecastDraftViews.toManualForecastDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualForecastDraftViews.toManualForecastDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
