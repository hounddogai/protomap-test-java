package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("code-416", "title-650");
        PeriodCloseTierView view = PeriodCloseTierViews.toPeriodCloseTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseTierViews.toPeriodCloseTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
