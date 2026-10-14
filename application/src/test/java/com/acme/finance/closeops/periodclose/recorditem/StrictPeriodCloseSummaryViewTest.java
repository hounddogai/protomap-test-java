package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictPeriodCloseSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("code-369", "title-228");
        StrictPeriodCloseSummaryView view = StrictPeriodCloseSummaryViews.toStrictPeriodCloseSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictPeriodCloseSummaryViews.toStrictPeriodCloseSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
