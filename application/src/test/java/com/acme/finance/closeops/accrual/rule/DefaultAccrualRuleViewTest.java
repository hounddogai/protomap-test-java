package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultAccrualRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultAccrualRule item = DefaultAccrualRules.newDefaultAccrualRule("code-273", "label-262");
        DefaultAccrualRuleView view = DefaultAccrualRuleViews.toDefaultAccrualRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultAccrualRuleViews.toDefaultAccrualRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
