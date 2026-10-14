package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("code-790", "title-927");
        PurchaseCardRuleView view = PurchaseCardRuleViews.toPurchaseCardRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardRuleViews.toPurchaseCardRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
