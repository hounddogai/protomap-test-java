package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("code-502", "title-339");
        PeriodCloseThresholdView view = PeriodCloseThresholdViews.toPeriodCloseThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseThresholdViews.toPeriodCloseThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
