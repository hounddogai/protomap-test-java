package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalBankStatementEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalBankStatementEntry item = RegionalBankStatementEntries.newRegionalBankStatementEntry("code-469", "name-787");
        RegionalBankStatementEntryView view = RegionalBankStatementEntryViews.toRegionalBankStatementEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalBankStatementEntryViews.toRegionalBankStatementEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
