package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("code-618", "label-492");
        PrimaryConsolidationDraftView view = PrimaryConsolidationDraftViews.toPrimaryConsolidationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryConsolidationDraftViews.toPrimaryConsolidationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
