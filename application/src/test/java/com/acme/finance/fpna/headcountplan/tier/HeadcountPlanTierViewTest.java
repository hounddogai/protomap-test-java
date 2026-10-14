package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("code-569", "title-339");
        HeadcountPlanTierView view = HeadcountPlanTierViews.toHeadcountPlanTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanTierViews.toHeadcountPlanTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
