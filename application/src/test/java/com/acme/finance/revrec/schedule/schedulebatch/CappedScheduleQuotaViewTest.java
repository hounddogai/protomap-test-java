package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedScheduleQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("code-73", "title-230");
        CappedScheduleQuotaView view = CappedScheduleQuotaViews.toCappedScheduleQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedScheduleQuotaViews.toCappedScheduleQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
