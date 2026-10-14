package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("code-290", "name-461");
        ReceiptEntryView view = ReceiptEntryViews.toReceiptEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptEntryViews.toReceiptEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
