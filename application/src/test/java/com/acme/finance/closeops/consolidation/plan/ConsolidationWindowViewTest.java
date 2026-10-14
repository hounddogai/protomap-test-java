package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("code-834", "label-22");
        ConsolidationWindowView view = ConsolidationWindowViews.toConsolidationWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationWindowViews.toConsolidationWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
