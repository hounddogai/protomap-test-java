package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientHeadcountPlanSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("code-59", "name-403");
        LenientHeadcountPlanSummaryView view = LenientHeadcountPlanSummaryViews.toLenientHeadcountPlanSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientHeadcountPlanSummaryViews.toLenientHeadcountPlanSummaryViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
