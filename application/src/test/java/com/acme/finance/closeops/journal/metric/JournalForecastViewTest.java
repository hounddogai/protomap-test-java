package com.acme.finance.closeops.journal.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalForecast item = JournalForecasts.newJournalForecast("code-349", "name-723");
        JournalForecastView view = JournalForecastViews.toJournalForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalForecastViews.toJournalForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
