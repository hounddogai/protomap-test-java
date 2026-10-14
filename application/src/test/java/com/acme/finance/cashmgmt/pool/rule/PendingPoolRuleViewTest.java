package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingPoolRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("code-427", "name-396");
        PendingPoolRuleView view = PendingPoolRuleViews.toPendingPoolRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingPoolRuleViews.toPendingPoolRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
