package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyJournalDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("code-814", "name-715");
        LegacyJournalDraftView view = LegacyJournalDraftViews.toLegacyJournalDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyJournalDraftViews.toLegacyJournalDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
