package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPeriodCloseRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPeriodCloseRollup item = FallbackPeriodCloseRollups.newFallbackPeriodCloseRollup("code-870", "label-671");
        FallbackPeriodCloseRollupView view = FallbackPeriodCloseRollupViews.toFallbackPeriodCloseRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPeriodCloseRollupViews.toFallbackPeriodCloseRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
