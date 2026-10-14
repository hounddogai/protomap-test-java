package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientPoolThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientPoolThreshold item = LenientPoolThresholds.newLenientPoolThreshold("code-21", "label-579");
        LenientPoolThresholdView view = LenientPoolThresholdViews.toLenientPoolThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientPoolThresholdViews.toLenientPoolThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
