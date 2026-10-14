package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveJournalQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("code-681", "label-341");
        AdaptiveJournalQuotaView view = AdaptiveJournalQuotaViews.toAdaptiveJournalQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveJournalQuotaViews.toAdaptiveJournalQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
