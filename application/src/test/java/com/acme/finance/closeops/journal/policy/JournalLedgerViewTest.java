package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalLedger item = JournalLedgers.newJournalLedger("code-365", "label-748");
        JournalLedgerView view = JournalLedgerViews.toJournalLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalLedgerViews.toJournalLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
