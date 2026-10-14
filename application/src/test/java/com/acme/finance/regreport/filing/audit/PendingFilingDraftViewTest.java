package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingFilingDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("code-356", "label-224");
        PendingFilingDraftView view = PendingFilingDraftViews.toPendingFilingDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingFilingDraftViews.toPendingFilingDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
