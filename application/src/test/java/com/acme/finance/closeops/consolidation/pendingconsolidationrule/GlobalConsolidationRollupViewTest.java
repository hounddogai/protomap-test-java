package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("code-194", "title-918");
        GlobalConsolidationRollupView view = GlobalConsolidationRollupViews.toGlobalConsolidationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalConsolidationRollupViews.toGlobalConsolidationRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
