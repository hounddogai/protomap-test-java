package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("code-820", "title-897");
        HeadcountPlanSummaryView view = HeadcountPlanSummaryViews.toHeadcountPlanSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanSummaryViews.toHeadcountPlanSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
