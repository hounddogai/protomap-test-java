package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalReceiptRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("code-263", "title-535");
        RegionalReceiptRuleView view = RegionalReceiptRuleViews.toRegionalReceiptRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalReceiptRuleViews.toRegionalReceiptRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
