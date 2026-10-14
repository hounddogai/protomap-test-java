package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedJournalDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("code-912", "name-99");
        BatchedJournalDraftView view = BatchedJournalDraftViews.toBatchedJournalDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedJournalDraftViews.toBatchedJournalDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
