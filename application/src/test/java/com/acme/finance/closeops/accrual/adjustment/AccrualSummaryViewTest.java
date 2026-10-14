package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualSummary item = AccrualSummaries.newAccrualSummary("code-403", "name-824");
        AccrualSummaryView view = AccrualSummaryViews.toAccrualSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualSummaryViews.toAccrualSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
