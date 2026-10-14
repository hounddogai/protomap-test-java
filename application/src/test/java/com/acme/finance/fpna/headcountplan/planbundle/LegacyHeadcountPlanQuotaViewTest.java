package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("code-864", "name-610");
        LegacyHeadcountPlanQuotaView view = LegacyHeadcountPlanQuotaViews.toLegacyHeadcountPlanQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyHeadcountPlanQuotaViews.toLegacyHeadcountPlanQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
