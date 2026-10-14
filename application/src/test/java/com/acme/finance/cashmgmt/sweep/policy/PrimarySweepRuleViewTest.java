package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimarySweepRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("code-221", "name-901");
        PrimarySweepRuleView view = PrimarySweepRuleViews.toPrimarySweepRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimarySweepRuleViews.toPrimarySweepRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
