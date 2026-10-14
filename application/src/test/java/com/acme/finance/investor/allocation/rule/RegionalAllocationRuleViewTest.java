package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalAllocationRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("code-783", "name-12");
        RegionalAllocationRuleView view = RegionalAllocationRuleViews.toRegionalAllocationRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalAllocationRuleViews.toRegionalAllocationRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
