package com.acme.finance.closeops.periodclose.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("code-592", "name-535");
        AdaptivePeriodCloseScoreView view = AdaptivePeriodCloseScoreViews.toAdaptivePeriodCloseScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptivePeriodCloseScoreViews.toAdaptivePeriodCloseScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
