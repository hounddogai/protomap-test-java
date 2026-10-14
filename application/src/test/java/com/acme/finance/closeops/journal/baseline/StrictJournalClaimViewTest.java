package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictJournalClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("code-230", "name-206");
        StrictJournalClaimView view = StrictJournalClaimViews.toStrictJournalClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictJournalClaimViews.toStrictJournalClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
