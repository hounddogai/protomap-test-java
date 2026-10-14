package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingDriverSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("code-530", "name-693");
        PendingDriverSummaryView view = PendingDriverSummaryViews.toPendingDriverSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingDriverSummaryViews.toPendingDriverSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
