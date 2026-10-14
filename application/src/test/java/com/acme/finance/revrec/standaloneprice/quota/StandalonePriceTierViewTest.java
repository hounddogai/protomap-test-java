package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("code-787", "name-42");
        StandalonePriceTierView view = StandalonePriceTierViews.toStandalonePriceTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceTierViews.toStandalonePriceTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
