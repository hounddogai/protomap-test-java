package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("code-574", "label-789");
        PrimaryStandalonePriceScoreView view = PrimaryStandalonePriceScoreViews.toPrimaryStandalonePriceScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryStandalonePriceScoreViews.toPrimaryStandalonePriceScoreViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
