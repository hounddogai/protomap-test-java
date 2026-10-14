package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("code-87", "name-846");
        ScheduledRatingSummaryView view = ScheduledRatingSummaryViews.toScheduledRatingSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledRatingSummaryViews.toScheduledRatingSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
