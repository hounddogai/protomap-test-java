package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("code-811", "label-866");
        PeriodCloseDraftView view = PeriodCloseDraftViews.toPeriodCloseDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseDraftViews.toPeriodCloseDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
