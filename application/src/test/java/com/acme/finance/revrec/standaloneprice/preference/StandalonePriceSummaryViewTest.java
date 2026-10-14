package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("code-536", "name-946");
        StandalonePriceSummaryView view = StandalonePriceSummaryViews.toStandalonePriceSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceSummaryViews.toStandalonePriceSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
