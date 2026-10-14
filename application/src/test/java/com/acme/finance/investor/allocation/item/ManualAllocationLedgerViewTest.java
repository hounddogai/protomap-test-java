package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualAllocationLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("code-817", "title-733");
        ManualAllocationLedgerView view = ManualAllocationLedgerViews.toManualAllocationLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualAllocationLedgerViews.toManualAllocationLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
