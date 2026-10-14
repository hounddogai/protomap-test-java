package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("code-702", "name-49");
        HeadcountPlanSegmentView view = HeadcountPlanSegmentViews.toHeadcountPlanSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanSegmentViews.toHeadcountPlanSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
