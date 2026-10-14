package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationDraft item = EliminationDrafts.newEliminationDraft("code-703", "title-54");
        EliminationDraftView view = EliminationDraftViews.toEliminationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationDraftViews.toEliminationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
