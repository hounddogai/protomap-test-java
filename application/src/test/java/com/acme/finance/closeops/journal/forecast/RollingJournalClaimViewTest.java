package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingJournalClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("code-303", "title-151");
        RollingJournalClaimView view = RollingJournalClaimViews.toRollingJournalClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingJournalClaimViews.toRollingJournalClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
