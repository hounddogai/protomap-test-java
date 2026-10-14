package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("code-537", "label-134");
        HeadcountPlanThresholdView view = HeadcountPlanThresholdViews.toHeadcountPlanThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanThresholdViews.toHeadcountPlanThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
