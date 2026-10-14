package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualJournalAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("code-543", "name-666");
        ManualJournalAdjustmentView view = ManualJournalAdjustmentViews.toManualJournalAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualJournalAdjustmentViews.toManualJournalAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
