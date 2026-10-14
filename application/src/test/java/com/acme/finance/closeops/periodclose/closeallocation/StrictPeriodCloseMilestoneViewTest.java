package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictPeriodCloseMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictPeriodCloseMilestone item = StrictPeriodCloseMilestones.newStrictPeriodCloseMilestone("code-966", "label-334");
        StrictPeriodCloseMilestoneView view = StrictPeriodCloseMilestoneViews.toStrictPeriodCloseMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictPeriodCloseMilestoneViews.toStrictPeriodCloseMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
