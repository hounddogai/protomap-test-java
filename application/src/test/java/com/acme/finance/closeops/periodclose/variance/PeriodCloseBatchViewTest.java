package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseBatch item = PeriodCloseBatches.newPeriodCloseBatch("code-400", "name-164");
        PeriodCloseBatchView view = PeriodCloseBatchViews.toPeriodCloseBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseBatchViews.toPeriodCloseBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
