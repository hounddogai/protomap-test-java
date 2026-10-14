package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictForecastDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("code-378", "name-855");
        StrictForecastDraftView view = StrictForecastDraftViews.toStrictForecastDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictForecastDraftViews.toStrictForecastDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
