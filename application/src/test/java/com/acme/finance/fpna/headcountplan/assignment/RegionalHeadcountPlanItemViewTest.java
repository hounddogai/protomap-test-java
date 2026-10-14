package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("code-888", "label-72");
        RegionalHeadcountPlanItemView view = RegionalHeadcountPlanItemViews.toRegionalHeadcountPlanItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalHeadcountPlanItemViews.toRegionalHeadcountPlanItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
