package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("code-377", "name-979");
        PrimaryReceiptRuleView view = PrimaryReceiptRuleViews.toPrimaryReceiptRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryReceiptRuleViews.toPrimaryReceiptRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
