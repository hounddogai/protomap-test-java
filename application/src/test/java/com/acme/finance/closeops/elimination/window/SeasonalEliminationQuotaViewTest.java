package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalEliminationQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalEliminationQuota item = SeasonalEliminationQuotas.newSeasonalEliminationQuota("code-285", "name-513");
        SeasonalEliminationQuotaView view = SeasonalEliminationQuotaViews.toSeasonalEliminationQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalEliminationQuotaViews.toSeasonalEliminationQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
