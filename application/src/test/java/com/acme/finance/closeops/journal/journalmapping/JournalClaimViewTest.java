package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalClaim item = JournalClaims.newJournalClaim("code-171", "label-213");
        JournalClaimView view = JournalClaimViews.toJournalClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalClaimViews.toJournalClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
