package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredConsolidationRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("code-75", "label-223");
        TieredConsolidationRuleView view = TieredConsolidationRuleViews.toTieredConsolidationRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredConsolidationRuleViews.toTieredConsolidationRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
