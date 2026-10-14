package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("code-638", "label-351");
        ReconciliationRuleView view = ReconciliationRuleViews.toReconciliationRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationRuleViews.toReconciliationRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
