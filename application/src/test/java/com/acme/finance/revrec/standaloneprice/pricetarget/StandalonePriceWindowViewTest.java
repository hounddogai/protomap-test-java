package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("code-227", "label-201");
        StandalonePriceWindowView view = StandalonePriceWindowViews.toStandalonePriceWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceWindowViews.toStandalonePriceWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
