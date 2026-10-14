package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationScore item = EliminationScores.newEliminationScore("code-832", "title-518");
        EliminationScoreView view = EliminationScoreViews.toEliminationScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationScoreViews.toEliminationScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
