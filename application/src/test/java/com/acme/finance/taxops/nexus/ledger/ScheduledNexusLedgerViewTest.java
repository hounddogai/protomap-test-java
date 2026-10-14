package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledNexusLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("code-798", "label-122");
        ScheduledNexusLedgerView view = ScheduledNexusLedgerViews.toScheduledNexusLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledNexusLedgerViews.toScheduledNexusLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
