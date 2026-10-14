package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("code-595", "name-930");
        BankStatementAllocationView view = BankStatementAllocationViews.toBankStatementAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementAllocationViews.toBankStatementAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
