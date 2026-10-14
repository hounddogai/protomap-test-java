package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("code-774", "title-742");
        HeadcountPlanQuotaView view = HeadcountPlanQuotaViews.toHeadcountPlanQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanQuotaViews.toHeadcountPlanQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
