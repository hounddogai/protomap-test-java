package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepQuota item = SweepQuotas.newSweepQuota("code-178", "label-683");
        SweepQuotaView view = SweepQuotaViews.toSweepQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepQuotaViews.toSweepQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
