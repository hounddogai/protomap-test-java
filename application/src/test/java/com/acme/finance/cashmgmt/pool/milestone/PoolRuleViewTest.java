package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolRule item = PoolRules.newPoolRule("code-414", "label-173");
        PoolRuleView view = PoolRuleViews.toPoolRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolRuleViews.toPoolRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
