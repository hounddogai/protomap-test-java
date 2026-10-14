package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepRule item = SweepRules.newSweepRule("code-220", "name-128");
        SweepRuleView view = SweepRuleViews.toSweepRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepRuleViews.toSweepRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
