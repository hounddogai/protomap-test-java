package com.acme.finance.regreport.statutoryreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("code-496", "label-633");
        StatutoryReturnDraftView view = StatutoryReturnDraftViews.toStatutoryReturnDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnDraftViews.toStatutoryReturnDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
