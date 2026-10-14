package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("code-404", "label-743");
        ConsolidationRuleView view = ConsolidationRuleViews.toConsolidationRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationRuleViews.toConsolidationRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
