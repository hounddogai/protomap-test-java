package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("code-944", "title-39");
        ReceiptPreferenceView view = ReceiptPreferenceViews.toReceiptPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptPreferenceViews.toReceiptPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
