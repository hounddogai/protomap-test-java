package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedPeriodCloseRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedPeriodCloseRule item = CappedPeriodCloseRules.newCappedPeriodCloseRule("code-658", "label-725");
        CappedPeriodCloseRuleView view = CappedPeriodCloseRuleViews.toCappedPeriodCloseRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedPeriodCloseRuleViews.toCappedPeriodCloseRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
