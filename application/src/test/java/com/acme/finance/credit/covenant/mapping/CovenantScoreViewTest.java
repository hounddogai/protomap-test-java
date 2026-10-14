package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantScore item = CovenantScores.newCovenantScore("code-510", "name-746");
        CovenantScoreView view = CovenantScoreViews.toCovenantScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantScoreViews.toCovenantScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
