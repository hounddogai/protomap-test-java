package com.acme.finance.closeops.journal.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalBatch item = JournalBatches.newJournalBatch("code-658", "title-807");
        JournalBatchView view = JournalBatchViews.toJournalBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalBatchViews.toJournalBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
