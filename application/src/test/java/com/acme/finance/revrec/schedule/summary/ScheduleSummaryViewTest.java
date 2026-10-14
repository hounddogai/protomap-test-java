package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("code-428", "name-262");
        ScheduleSummaryView view = ScheduleSummaryViews.toScheduleSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleSummaryViews.toScheduleSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
