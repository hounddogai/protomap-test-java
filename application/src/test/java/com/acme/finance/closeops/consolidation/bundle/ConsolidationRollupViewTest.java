package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("code-792", "label-107");
        ConsolidationRollupView view = ConsolidationRollupViews.toConsolidationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationRollupViews.toConsolidationRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
