package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientScheduleSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientScheduleSummary item = LenientScheduleSummaries.newLenientScheduleSummary("code-802", "name-724");
        LenientScheduleSummaryView view = LenientScheduleSummaryViews.toLenientScheduleSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientScheduleSummaryViews.toLenientScheduleSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
