package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantSummary item = CovenantSummaries.newCovenantSummary("code-988", "title-251");
        CovenantSummaryView view = CovenantSummaryViews.toCovenantSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantSummaryViews.toCovenantSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
