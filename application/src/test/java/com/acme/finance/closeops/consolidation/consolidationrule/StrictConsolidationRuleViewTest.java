package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictConsolidationRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictConsolidationRule item = StrictConsolidationRules.newStrictConsolidationRule("code-244", "title-196");
        StrictConsolidationRuleView view = StrictConsolidationRuleViews.toStrictConsolidationRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictConsolidationRuleViews.toStrictConsolidationRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
