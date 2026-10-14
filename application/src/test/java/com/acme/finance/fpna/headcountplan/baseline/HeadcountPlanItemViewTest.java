package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("code-683", "title-204");
        HeadcountPlanItemView view = HeadcountPlanItemViews.toHeadcountPlanItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanItemViews.toHeadcountPlanItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
