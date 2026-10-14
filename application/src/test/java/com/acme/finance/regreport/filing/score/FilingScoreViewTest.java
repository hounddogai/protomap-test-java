package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingScore item = FilingScores.newFilingScore("code-264", "title-292");
        FilingScoreView view = FilingScoreViews.toFilingScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingScoreViews.toFilingScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
