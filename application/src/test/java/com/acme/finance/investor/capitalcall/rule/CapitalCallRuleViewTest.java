package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("code-526", "label-100");
        CapitalCallRuleView view = CapitalCallRuleViews.toCapitalCallRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallRuleViews.toCapitalCallRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
