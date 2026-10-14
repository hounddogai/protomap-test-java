package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingLedger item = BillingLedgers.newBillingLedger("code-732", "label-899");
        BillingLedgerView view = BillingLedgerViews.toBillingLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingLedgerViews.toBillingLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
