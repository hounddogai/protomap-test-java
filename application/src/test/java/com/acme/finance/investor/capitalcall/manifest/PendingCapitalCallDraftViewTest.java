package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingCapitalCallDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("code-455", "label-636");
        PendingCapitalCallDraftView view = PendingCapitalCallDraftViews.toPendingCapitalCallDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingCapitalCallDraftViews.toPendingCapitalCallDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
