package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalDraft item = RenewalDrafts.newRenewalDraft("code-672", "name-306");
        RenewalDraftView view = RenewalDraftViews.toRenewalDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalDraftViews.toRenewalDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
