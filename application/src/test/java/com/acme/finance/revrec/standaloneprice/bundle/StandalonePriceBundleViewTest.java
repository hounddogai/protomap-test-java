package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("code-594", "title-989");
        StandalonePriceBundleView view = StandalonePriceBundleViews.toStandalonePriceBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceBundleViews.toStandalonePriceBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
