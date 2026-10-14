package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalJournalForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("code-325", "title-855");
        RegionalJournalForecastView view = RegionalJournalForecastViews.toRegionalJournalForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalJournalForecastViews.toRegionalJournalForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
