package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedEliminationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("code-482", "title-492");
        CappedEliminationDraftView view = CappedEliminationDraftViews.toCappedEliminationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedEliminationDraftViews.toCappedEliminationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
