package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("code-939", "name-8");
        PeriodCloseRollupView view = PeriodCloseRollupViews.toPeriodCloseRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseRollupViews.toPeriodCloseRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
