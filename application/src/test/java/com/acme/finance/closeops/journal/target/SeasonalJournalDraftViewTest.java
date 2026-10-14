package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalJournalDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("code-171", "title-549");
        SeasonalJournalDraftView view = SeasonalJournalDraftViews.toSeasonalJournalDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalJournalDraftViews.toSeasonalJournalDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
