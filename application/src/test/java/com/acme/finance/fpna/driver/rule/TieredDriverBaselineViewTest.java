package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredDriverBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("code-830", "label-26");
        TieredDriverBaselineView view = TieredDriverBaselineViews.toTieredDriverBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredDriverBaselineViews.toTieredDriverBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
