package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledConsolidationQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("code-22", "label-412");
        ScheduledConsolidationQuotaView view = ScheduledConsolidationQuotaViews.toScheduledConsolidationQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledConsolidationQuotaViews.toScheduledConsolidationQuotaViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
