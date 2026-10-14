package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPeriodCloseTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("code-678", "name-349");
        ManualPeriodCloseTierView view = ManualPeriodCloseTierViews.toManualPeriodCloseTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPeriodCloseTierViews.toManualPeriodCloseTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
