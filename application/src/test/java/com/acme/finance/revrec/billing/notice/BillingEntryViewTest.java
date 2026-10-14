package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingEntry item = BillingEntries.newBillingEntry("code-189", "label-690");
        BillingEntryView view = BillingEntryViews.toBillingEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingEntryViews.toBillingEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
