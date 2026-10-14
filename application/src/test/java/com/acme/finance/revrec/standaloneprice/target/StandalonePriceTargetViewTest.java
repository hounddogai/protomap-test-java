package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("code-709", "title-20");
        StandalonePriceTargetView view = StandalonePriceTargetViews.toStandalonePriceTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceTargetViews.toStandalonePriceTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
