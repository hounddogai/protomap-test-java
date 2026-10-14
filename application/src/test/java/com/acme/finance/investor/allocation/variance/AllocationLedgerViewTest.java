package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-177", "name-270");
        AllocationLedgerView view = AllocationLedgerViews.toAllocationLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationLedgerViews.toAllocationLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
