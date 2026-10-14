package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseLedger item = LeaseLedgers.newLeaseLedger("code-25", "name-562");
        LeaseLedgerView view = LeaseLedgerViews.toLeaseLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseLedgerViews.toLeaseLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
