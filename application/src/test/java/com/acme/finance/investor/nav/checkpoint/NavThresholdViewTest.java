package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavThreshold item = NavThresholds.newNavThreshold("code-603", "title-669");
        NavThresholdView view = NavThresholdViews.toNavThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavThresholdViews.toNavThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
