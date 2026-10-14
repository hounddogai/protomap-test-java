package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingRule item = BillingRules.newBillingRule("code-240", "label-296");
        BillingRuleView view = BillingRuleViews.toBillingRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingRuleViews.toBillingRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
