package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingDeferralDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("code-431", "label-378");
        PendingDeferralDraftView view = PendingDeferralDraftViews.toPendingDeferralDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingDeferralDraftViews.toPendingDeferralDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
