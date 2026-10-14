package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalScore item = JournalScores.newJournalScore("code-671", "title-449");
        JournalScoreView view = JournalScoreViews.toJournalScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalScoreViews.toJournalScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
