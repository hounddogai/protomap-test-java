package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationQuota item = EliminationQuotas.newEliminationQuota("code-783", "name-622");
        EliminationQuotaView view = EliminationQuotaViews.toEliminationQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationQuotaViews.toEliminationQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
