package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("code-547", "label-969");
        ConsolidationSummaryView view = ConsolidationSummaryViews.toConsolidationSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationSummaryViews.toConsolidationSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
