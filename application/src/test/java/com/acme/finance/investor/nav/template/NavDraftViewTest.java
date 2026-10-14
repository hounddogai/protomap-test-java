package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavDraft item = NavDrafts.newNavDraft("code-515", "label-685");
        NavDraftView view = NavDraftViews.toNavDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavDraftViews.toNavDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
