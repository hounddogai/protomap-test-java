package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingConsolidationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("code-395", "label-879");
        PendingConsolidationDraftView view = PendingConsolidationDraftViews.toPendingConsolidationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingConsolidationDraftViews.toPendingConsolidationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
