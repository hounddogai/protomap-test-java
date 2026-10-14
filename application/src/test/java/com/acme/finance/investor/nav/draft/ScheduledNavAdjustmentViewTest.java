package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("code-778", "title-780");
        ScheduledNavAdjustmentView view = ScheduledNavAdjustmentViews.toScheduledNavAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledNavAdjustmentViews.toScheduledNavAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
