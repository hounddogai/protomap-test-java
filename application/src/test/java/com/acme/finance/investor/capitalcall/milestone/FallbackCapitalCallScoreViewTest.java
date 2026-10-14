package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("code-834", "label-94");
        FallbackCapitalCallScoreView view = FallbackCapitalCallScoreViews.toFallbackCapitalCallScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackCapitalCallScoreViews.toFallbackCapitalCallScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
