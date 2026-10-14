package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("code-685", "title-267");
        BankStatementEntryView view = BankStatementEntryViews.toBankStatementEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementEntryViews.toBankStatementEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
