package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredNavThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("code-61", "name-931");
        TieredNavThresholdView view = TieredNavThresholdViews.toTieredNavThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredNavThresholdViews.toTieredNavThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
