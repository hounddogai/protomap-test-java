package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingStandalonePriceScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingStandalonePriceScore item = RollingStandalonePriceScores.newRollingStandalonePriceScore("code-93", "name-609");
        RollingStandalonePriceScoreView view = RollingStandalonePriceScoreViews.toRollingStandalonePriceScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingStandalonePriceScoreViews.toRollingStandalonePriceScoreViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
