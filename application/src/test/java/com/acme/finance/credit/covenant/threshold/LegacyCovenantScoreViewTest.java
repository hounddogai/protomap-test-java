package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCovenantScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("code-793", "name-997");
        LegacyCovenantScoreView view = LegacyCovenantScoreViews.toLegacyCovenantScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCovenantScoreViews.toLegacyCovenantScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
