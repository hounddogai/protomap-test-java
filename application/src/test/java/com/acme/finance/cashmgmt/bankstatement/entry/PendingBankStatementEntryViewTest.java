package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingBankStatementEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingBankStatementEntry item = PendingBankStatementEntries.newPendingBankStatementEntry("code-933", "name-490");
        PendingBankStatementEntryView view = PendingBankStatementEntryViews.toPendingBankStatementEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingBankStatementEntryViews.toPendingBankStatementEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
