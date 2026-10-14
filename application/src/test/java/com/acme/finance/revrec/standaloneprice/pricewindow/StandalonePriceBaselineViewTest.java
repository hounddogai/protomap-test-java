package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("code-662", "name-853");
        StandalonePriceBaselineView view = StandalonePriceBaselineViews.toStandalonePriceBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceBaselineViews.toStandalonePriceBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
