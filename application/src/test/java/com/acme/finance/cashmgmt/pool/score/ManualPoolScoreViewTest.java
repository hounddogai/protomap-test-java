package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPoolScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("code-289", "title-89");
        ManualPoolScoreView view = ManualPoolScoreViews.toManualPoolScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPoolScoreViews.toManualPoolScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
