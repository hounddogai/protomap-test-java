package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptTier item = ReceiptTiers.newReceiptTier("code-419", "label-881");
        ReceiptTierView view = ReceiptTierViews.toReceiptTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptTierViews.toReceiptTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
