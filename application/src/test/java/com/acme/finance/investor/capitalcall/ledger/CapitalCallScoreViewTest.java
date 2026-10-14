package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallScore item = CapitalCallScores.newCapitalCallScore("code-948", "title-368");
        CapitalCallScoreView view = CapitalCallScoreViews.toCapitalCallScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallScoreViews.toCapitalCallScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
