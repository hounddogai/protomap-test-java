package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("code-255", "label-211");
        StandalonePriceAdjustmentView view = StandalonePriceAdjustmentViews.toStandalonePriceAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceAdjustmentViews.toStandalonePriceAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
