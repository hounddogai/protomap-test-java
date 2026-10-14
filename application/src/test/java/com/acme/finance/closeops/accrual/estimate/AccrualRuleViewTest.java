package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualRule item = AccrualRules.newAccrualRule("code-53", "name-479");
        AccrualRuleView view = AccrualRuleViews.toAccrualRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualRuleViews.toAccrualRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
