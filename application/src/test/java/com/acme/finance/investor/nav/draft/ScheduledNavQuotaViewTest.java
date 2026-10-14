package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledNavQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("code-430", "name-90");
        ScheduledNavQuotaView view = ScheduledNavQuotaViews.toScheduledNavQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledNavQuotaViews.toScheduledNavQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
